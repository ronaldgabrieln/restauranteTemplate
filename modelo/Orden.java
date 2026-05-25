package oop.restaurante.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Orden {

    private static int contador = 1;

    private final int id;
    private final LocalDateTime fechaCreacion;
    private final ArrayList<ItemOrden> items;

    public Orden() {
        this.id = contador++;
        this.fechaCreacion = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void agregarItem(Platillo platillo) {
        if (platillo == null) {
            throw new IllegalArgumentException("No se puede agregar un platillo nulo.");
        }
        items.add(new ItemOrden(platillo));
    }

    public List<ItemOrden> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean estaCompletada() {
        if (items.isEmpty()) {
            return false;
        }
        for (ItemOrden item : items) {
            if (!item.estaCompletado()) {
                return false;
            }
        }
        return true;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemOrden item : items) {
            total += item.getPlatillo().getPrecio();
        }
        return total;
    }

    public int cantidadPendientes() {
        int n = 0;
        for (ItemOrden item : items) {
            if (item.estaPendiente()) {
                n++;
            }
        }
        return n;
    }
}
