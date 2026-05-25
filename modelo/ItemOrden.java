package oop.restaurante.modelo;

/**
 * Un platillo dentro de una orden, con su estado y quién lo preparó.
 */
public class ItemOrden {

    private final Platillo platillo;
    private EstadoItem estado;
    private String nombreCocinero;
    private String instrumentoUsado;

    public ItemOrden(Platillo platillo) {
        if (platillo == null) {
            throw new IllegalArgumentException("El platillo no puede ser nulo.");
        }
        this.platillo = platillo;
        this.estado = EstadoItem.PENDIENTE;
    }

    public Platillo getPlatillo() {
        return platillo;
    }

    public EstadoItem getEstado() {
        return estado;
    }

    public synchronized void marcarEnPreparacion(String cocinero, String instrumento) {
        if (estado != EstadoItem.PENDIENTE) {
            throw new IllegalStateException("El platillo ya fue tomado o completado.");
        }
        if (cocinero == null || cocinero.isBlank()) {
            throw new IllegalArgumentException("El nombre del cocinero es obligatorio.");
        }
        this.estado = EstadoItem.EN_PREPARACION;
        this.nombreCocinero = cocinero.trim();
        this.instrumentoUsado = instrumento != null ? instrumento : "N/D";
    }

    public synchronized void marcarCompletado() {
        if (estado != EstadoItem.EN_PREPARACION) {
            throw new IllegalStateException("Solo se puede completar un platillo en preparación.");
        }
        this.estado = EstadoItem.COMPLETADO;
    }

    public boolean estaPendiente() {
        return estado == EstadoItem.PENDIENTE;
    }

    public boolean estaCompletado() {
        return estado == EstadoItem.COMPLETADO;
    }

    public String getNombreCocinero() {
        return nombreCocinero;
    }

    public String getInstrumentoUsado() {
        return instrumentoUsado;
    }
}
