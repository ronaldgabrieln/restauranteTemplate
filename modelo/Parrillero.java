package oop.restaurante.modelo;

import oop.restaurante.negocio.ColaTrabajo;

/**
 * Solo prepara platos fuertes y únicamente puede usar una parrilla.
 */
public class Parrillero extends Cocinero {

    private final Parrilla parrilla;

    public Parrillero(String nombre, Parrilla parrilla, ColaTrabajo cola) {
        super(nombre, TipoPlatillo.PLATO_FUERTE, parrilla, cola);
        if (parrilla == null) {
            throw new IllegalArgumentException("El parrillero debe tener una parrilla asignada.");
        }
        this.parrilla = parrilla;
    }

    public Parrilla getParrilla() {
        return parrilla;
    }
}
