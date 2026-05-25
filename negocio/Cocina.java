package oop.restaurante.negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import oop.restaurante.modelo.Cocinero;
import oop.restaurante.modelo.CocineroEntradas;
import oop.restaurante.modelo.Estufa;
import oop.restaurante.modelo.Horno;
import oop.restaurante.modelo.Parrilla;
import oop.restaurante.modelo.Parrillero;
import oop.restaurante.modelo.Repostero;
import oop.restaurante.persistencia.GestorArchivos;

/**
 * Administra la plantilla de cocineros (ArrayList) y arranca los hilos de trabajo.
 */
public class Cocina {

    private final ArrayList<Cocinero> plantilla;
    private final ColaTrabajo colaTrabajo;

    public Cocina(ColaTrabajo colaTrabajo) {
        this.colaTrabajo = colaTrabajo;
        this.plantilla = new ArrayList<>();
        crearPlantillaPorDefecto();
    }

    private void crearPlantillaPorDefecto() {
        plantilla.add(new CocineroEntradas("Ana García",
                new Estufa("Estufa industrial", 6), colaTrabajo));
        plantilla.add(new Parrillero("Carlos Méndez",
                new Parrilla("Parrilla de carbón", 220), colaTrabajo));
        plantilla.add(new Repostero("Laura Rivas",
                new Horno("Horno pastelero", true), colaTrabajo));
    }

    public void iniciarTurno() {
        for (Cocinero cocinero : plantilla) {
            if (!cocinero.isAlive()) {
                cocinero.start();
            }
        }
        System.out.println("\n--- Personal de cocina en servicio ---");
        for (Cocinero c : plantilla) {
            System.out.println("  • " + c);
        }
        System.out.println("--------------------------------------\n");
    }

    public void cerrarTurno() {
        for (Cocinero cocinero : plantilla) {
            cocinero.detener();
        }
        for (Cocinero cocinero : plantilla) {
            try {
                cocinero.join(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public List<Cocinero> getPlantilla() {
        return Collections.unmodifiableList(plantilla);
    }

    public ColaTrabajo getColaTrabajo() {
        return colaTrabajo;
    }
}
