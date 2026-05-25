package oop.restaurante.modelo;

public class PlatoFuerte extends Platillo {

    private String terminoCoccion;

    public PlatoFuerte(String nombre, double precio, int tiempoPreparacionSegundos, String terminoCoccion) {
        super(nombre, precio, tiempoPreparacionSegundos, TipoPlatillo.PLATO_FUERTE);
        setTerminoCoccion(terminoCoccion);
    }

    public String getTerminoCoccion() {
        return terminoCoccion;
    }

    public final void setTerminoCoccion(String terminoCoccion) {
        if (terminoCoccion == null || terminoCoccion.isBlank()) {
            throw new IllegalArgumentException("El término de cocción es obligatorio.");
        }
        this.terminoCoccion = terminoCoccion.trim();
    }

    @Override
    public String getDetalleEspecifico() {
        return "Término: " + terminoCoccion;
    }
}
