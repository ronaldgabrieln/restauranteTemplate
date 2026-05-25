package oop.restaurante.modelo;

public class Horno extends Instrumento {

    private boolean conveccion;

    public Horno(String nombre, boolean conveccion) {
        super(nombre, TipoPlatillo.POSTRE);
        this.conveccion = conveccion;
    }

    public boolean isConveccion() {
        return conveccion;
    }

    public void setConveccion(boolean conveccion) {
        this.conveccion = conveccion;
    }

    @Override
    public String toString() {
        return super.toString() + (conveccion ? " [convección]" : " [estático]");
    }
}
