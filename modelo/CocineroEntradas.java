package oop.restaurante.modelo;

import oop.restaurante.negocio.ColaTrabajo;

/**
 * Solo prepara entradas y únicamente puede usar una estufa.
 */
public class CocineroEntradas extends Cocinero {

    private final Estufa estufa;

    public CocineroEntradas(String nombre, Estufa estufa, ColaTrabajo cola) {
        super(nombre, TipoPlatillo.ENTRADA, estufa, cola);
        if (estufa == null) {
            throw new IllegalArgumentException("El cocinero de entradas debe tener una estufa asignada.");
        }
        this.estufa = estufa;
    }

    public Estufa getEstufa() {
        return estufa;
    }
}
