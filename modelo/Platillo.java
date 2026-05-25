package oop.restaurante.modelo;

/**
 * Clase padre de todos los platillos del menú.
 */
public abstract class Platillo {

    private String nombre;
    private double precio;
    private int tiempoPreparacionSegundos;
    private final TipoPlatillo tipo;

    protected Platillo(String nombre, double precio, int tiempoPreparacionSegundos, TipoPlatillo tipo) {
        setNombre(nombre);
        setPrecio(precio);
        setTiempoPreparacionSegundos(tiempoPreparacionSegundos);
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de platillo no puede ser nulo.");
        }
        this.tipo = tipo;
    }

    public final TipoPlatillo getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del platillo es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public final void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public int getTiempoPreparacionSegundos() {
        return tiempoPreparacionSegundos;
    }

    public final void setTiempoPreparacionSegundos(int tiempoPreparacionSegundos) {
        if (tiempoPreparacionSegundos <= 0) {
            throw new IllegalArgumentException("El tiempo de preparación debe ser mayor a cero.");
        }
        this.tiempoPreparacionSegundos = tiempoPreparacionSegundos;
    }

    public abstract String getDetalleEspecifico();

    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f (%d s) | %s",
                tipo, nombre, precio, tiempoPreparacionSegundos, getDetalleEspecifico());
    }
}
