package oop.restaurante.modelo;

import oop.restaurante.negocio.ColaTrabajo;

/**
 * Solo prepara postres y únicamente puede usar un horno.
 */
public class Repostero extends Cocinero {

    private final Horno horno;

    public Repostero(String nombre, Horno horno, ColaTrabajo cola) {
        super(nombre, TipoPlatillo.POSTRE, horno, cola);
        if (horno == null) {
            throw new IllegalArgumentException("El repostero debe tener un horno asignado.");
        }
        this.horno = horno;
    }

    public Horno getHorno() {
        return horno;
    }
}
