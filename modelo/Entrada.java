package oop.restaurante.modelo;

public class Entrada extends Platillo {

    private String temperaturaServicio;

    public Entrada(String nombre, double precio, int tiempoPreparacionSegundos, String temperaturaServicio) {
        super(nombre, precio, tiempoPreparacionSegundos, TipoPlatillo.ENTRADA);
        setTemperaturaServicio(temperaturaServicio);
    }

    public String getTemperaturaServicio() {
        return temperaturaServicio;
    }

    public final void setTemperaturaServicio(String temperaturaServicio) {
        if (temperaturaServicio == null || temperaturaServicio.isBlank()) {
            throw new IllegalArgumentException("La temperatura de servicio es obligatoria.");
        }
        this.temperaturaServicio = temperaturaServicio.trim();
    }

    @Override
    public String getDetalleEspecifico() {
        return "Servicio: " + temperaturaServicio;
    }
}
