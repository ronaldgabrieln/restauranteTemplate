package oop.restaurante.modelo;

public class Postre extends Platillo {

    private boolean vegano;

    public Postre(String nombre, double precio, int tiempoPreparacionSegundos, boolean vegano) {
        super(nombre, precio, tiempoPreparacionSegundos, TipoPlatillo.POSTRE);
        this.vegano = vegano;
    }

    public boolean isVegano() {
        return vegano;
    }

    public void setVegano(boolean vegano) {
        this.vegano = vegano;
    }

    @Override
    public String getDetalleEspecifico() {
        return vegano ? "Vegano" : "No vegano";
    }
}
