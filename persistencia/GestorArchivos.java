package oop.restaurante.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import oop.restaurante.modelo.Entrada;
import oop.restaurante.modelo.ItemOrden;
import oop.restaurante.modelo.Orden;
import oop.restaurante.modelo.Platillo;
import oop.restaurante.modelo.PlatoFuerte;
import oop.restaurante.modelo.Postre;
import oop.restaurante.modelo.TipoPlatillo;

public class GestorArchivos {

    public static final String ARCHIVO_MENU = "menu.txt";
    public static final String ARCHIVO_BITACORA = "bitacora_ventas.txt";

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter FORMATO_DIA = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final Path rutaMenu;
    private final Path rutaBitacora;

    public GestorArchivos() {
        this(Paths.get(ARCHIVO_MENU), Paths.get(ARCHIVO_BITACORA));
    }

    public GestorArchivos(Path rutaMenu, Path rutaBitacora) {
        this.rutaMenu = rutaMenu;
        this.rutaBitacora = rutaBitacora;
    }

    public List<Platillo> cargarMenu() throws IOException {
        if (!Files.exists(rutaMenu)) {
            throw new IOException("No se encontró el archivo de menú: " + rutaMenu.toAbsolutePath());
        }
        ArrayList<Platillo> lista = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(rutaMenu, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = reader.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }
                lista.add(parsearPlatillo(linea, numeroLinea));
            }
        }
        if (lista.isEmpty()) {
            throw new IOException("El archivo de menú no contiene platillos válidos.");
        }
        return lista;
    }

    private Platillo parsearPlatillo(String linea, int numeroLinea) {
        String[] partes = linea.split("\\|");
        if (partes.length < 5) {
            throw new IllegalArgumentException(
                    "Línea " + numeroLinea + " inválida (se esperan 5 campos separados por |): " + linea);
        }
        TipoPlatillo tipo = parsearTipo(partes[0].trim(), numeroLinea);
        String nombre = partes[1].trim();
        double precio = Double.parseDouble(partes[2].trim());
        int tiempo = Integer.parseInt(partes[3].trim());
        String extra = partes[4].trim();

        return switch (tipo) {
            case ENTRADA -> new Entrada(nombre, precio, tiempo, extra);
            case PLATO_FUERTE -> new PlatoFuerte(nombre, precio, tiempo, extra);
            case POSTRE -> new Postre(nombre, precio, tiempo, parsearBooleano(extra, numeroLinea));
        };
    }

    private TipoPlatillo parsearTipo(String texto, int numeroLinea) {
        return switch (texto.toUpperCase()) {
            case "ENTRADA" -> TipoPlatillo.ENTRADA;
            case "PLATO_FUERTE", "FUERTE", "PLATO FUERTE" -> TipoPlatillo.PLATO_FUERTE;
            case "POSTRE" -> TipoPlatillo.POSTRE;
            default -> throw new IllegalArgumentException(
                    "Tipo desconocido en línea " + numeroLinea + ": " + texto);
        };
    }

    private boolean parsearBooleano(String texto, int numeroLinea) {
        String t = texto.toLowerCase();
        if (t.equals("true") || t.equals("si") || t.equals("sí") || t.equals("vegano")) {
            return true;
        }
        if (t.equals("false") || t.equals("no") || t.equals("no vegano")) {
            return false;
        }
        throw new IllegalArgumentException("Valor vegano inválido en línea " + numeroLinea + ": " + texto);
    }

    public synchronized void registrarVenta(Orden orden) {
        try {
            Files.createDirectories(rutaBitacora.getParent() != null
                    ? rutaBitacora.getParent()
                    : Paths.get("."));
            String ticket = construirTicket(orden);
            Files.writeString(rutaBitacora, ticket, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Error al registrar venta: " + e.getMessage());
        }
    }

    private String construirTicket(Orden orden) {
        LocalDateTime ahora = LocalDateTime.now();
        StringBuilder sb = new StringBuilder();
        sb.append("=== TICKET ORDEN #").append(orden.getId()).append(" ===\n");
        sb.append("Fecha venta: ").append(ahora.format(FORMATO_FECHA)).append("\n");
        sb.append("Fecha (filtro): ").append(ahora.format(FORMATO_DIA)).append("\n");
        for (ItemOrden item : orden.getItems()) {
            Platillo p = item.getPlatillo();
            sb.append("  - ").append(p.getNombre())
                    .append(" [").append(p.getTipo()).append("] $")
                    .append(String.format("%.2f", p.getPrecio()))
                    .append(" | Cocinero: ").append(item.getNombreCocinero())
                    .append(" | Instrumento: ").append(item.getInstrumentoUsado())
                    .append("\n");
        }
        sb.append("Total: $").append(String.format("%.2f", orden.calcularTotal())).append("\n");
        sb.append("---\n");
        return sb.toString();
    }

    public String leerBitacoraCompleta() throws IOException {
        if (!Files.exists(rutaBitacora)) {
            return "Aún no hay ventas registradas en " + ARCHIVO_BITACORA + ".";
        }
        return Files.readString(rutaBitacora, StandardCharsets.UTF_8);
    }

    public String leerBitacoraPorFecha(String fecha) throws IOException {
        if (fecha == null || !fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Use el formato de fecha yyyy-MM-dd (ej. 2026-05-25).");
        }
        if (!Files.exists(rutaBitacora)) {
            return "No hay ventas para la fecha " + fecha + ".";
        }
        String marcador = "Fecha (filtro): " + fecha;
        String contenido = Files.readString(rutaBitacora, StandardCharsets.UTF_8);
        String[] tickets = contenido.split("=== TICKET");
        StringBuilder resultado = new StringBuilder();
        resultado.append("--- Ventas del ").append(fecha).append(" ---\n");
        boolean encontrado = false;
        for (String bloque : tickets) {
            if (bloque.contains(marcador)) {
                encontrado = true;
                resultado.append("=== TICKET").append(bloque);
            }
        }
        if (!encontrado) {
            return "No se encontraron ventas para la fecha " + fecha + ".";
        }
        return resultado.toString();
    }
}
