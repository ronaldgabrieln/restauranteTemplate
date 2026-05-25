package oop.restaurante;

import java.io.IOException;
import java.util.Scanner;

import oop.restaurante.modelo.Orden;
import oop.restaurante.modelo.Platillo;
import oop.restaurante.negocio.Cocina;
import oop.restaurante.negocio.ColaTrabajo;
import oop.restaurante.negocio.MenuRestaurante;
import oop.restaurante.persistencia.GestorArchivos;

/**
 * Simulación del flujo de trabajo en la cocina de un restaurante.
 */
public class Restaurante {

    private final MenuRestaurante menu;
    private final GestorArchivos gestorArchivos;
    private final ColaTrabajo colaTrabajo;
    private final Cocina cocina;
    private final Scanner entrada;

    public Restaurante() {
        this.entrada = new Scanner(System.in);
        this.gestorArchivos = new GestorArchivos();
        this.menu = new MenuRestaurante();
        this.colaTrabajo = new ColaTrabajo(gestorArchivos);
        this.cocina = new Cocina(colaTrabajo);
    }

    public static void main(String[] args) {
        Restaurante app = new Restaurante();
        try {
            app.inicializar();
            app.ejecutarMenu();
        } catch (IOException e) {
            System.err.println("Error al iniciar: " + e.getMessage());
        } finally {
            app.finalizar();
        }
    }

    private void inicializar() throws IOException {
        menu.establecerPlatillos(gestorArchivos.cargarMenu());
        cocina.iniciarTurno();
        System.out.println("Menú cargado desde " + GestorArchivos.ARCHIVO_MENU + " ("
                + menu.getPlatillos().size() + " platillos).");
        System.out.println("Órdenes completadas se guardan en " + GestorArchivos.ARCHIVO_BITACORA + ".");
    }

    private void ejecutarMenu() {
        boolean salir = false;
        while (!salir) {
            mostrarOpciones();
            System.out.print("Opción: ");
            String opcion = entrada.nextLine().trim();
            switch (opcion) {
                case "1" -> mostrarMenu();
                case "2" -> agregarOrden();
                case "3" -> verReporteCompletadas();
                case "4" -> verReportePorFecha();
                case "5" -> salir = true;
                default -> System.out.println("Opción no válida. Elija del 1 al 5.");
            }
        }
    }

    private void mostrarOpciones() {
        System.out.println("\n========== RESTAURANTE - COCINA ==========");
        System.out.println("1) Mostrar menú");
        System.out.println("2) Agregar nueva orden");
        System.out.println("3) Ver reporte de órdenes completadas");
        System.out.println("4) Ver reporte de órdenes por fecha");
        System.out.println("5) Salir");
        System.out.println("Órdenes en cola: " + colaTrabajo.cantidadPendientes());
        System.out.println("==========================================");
    }

    private void mostrarMenu() {
        System.out.println(menu.mostrarMenuNumerado());
    }

    private void agregarOrden() {
        if (menu.estaVacio()) {
            System.out.println("No hay platillos en el menú.");
            return;
        }
        System.out.println(menu.mostrarMenuNumerado());
        Orden orden = new Orden();
        boolean agregarMas = true;
        while (agregarMas) {
            System.out.print("Número de platillo (0 para terminar la orden): ");
            try {
                int num = Integer.parseInt(entrada.nextLine().trim());
                if (num == 0) {
                    agregarMas = false;
                } else {
                    Platillo copia = menu.obtenerPorIndice(num - 1);
                    orden.agregarItem(copia);
                    System.out.println("Agregado: " + copia.getNombre());
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Número fuera del menú.");
            }
        }
        if (orden.getItems().isEmpty()) {
            System.out.println("La orden quedó vacía; no se encoló.");
            return;
        }
        colaTrabajo.encolarOrden(orden);
        System.out.printf("Orden #%d registrada con %d platillo(s). Total estimado: $%.2f%n",
                orden.getId(), orden.getItems().size(), orden.calcularTotal());
    }

    private void verReporteCompletadas() {
        try {
            System.out.println("\n" + gestorArchivos.leerBitacoraCompleta());
        } catch (IOException e) {
            System.out.println("No se pudo leer la bitácora: " + e.getMessage());
        }
    }

    private void verReportePorFecha() {
        System.out.print("Fecha (yyyy-MM-dd): ");
        String fecha = entrada.nextLine().trim();
        try {
            System.out.println("\n" + gestorArchivos.leerBitacoraPorFecha(fecha));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("No se pudo leer la bitácora: " + e.getMessage());
        }
    }

    private void finalizar() {
        System.out.println("\nCerrando cocina...");
        cocina.cerrarTurno();
        entrada.close();
        System.out.println("Hasta pronto.");
    }
}
