package oop.restaurante.modelo;

public class Estufa extends Instrumento {

    private int quemadores;

    public Estufa(String nombre, int quemadores) {
        super(nombre, TipoPlatillo.ENTRADA);
        setQuemadores(quemadores);
    }

    public int getQuemadores() {
        return quemadores;
    }

    public final void setQuemadores(int quemadores) {
        if (quemadores < 1 || quemadores > 8) {
            throw new IllegalArgumentException("La estufa debe tener entre 1 y 8 quemadores.");
        }
        this.quemadores = quemadores;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + quemadores + " quemadores";
    }
}
