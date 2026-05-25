package oop.restaurante.negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import oop.restaurante.modelo.Cocinero;
import oop.restaurante.modelo.ItemOrden;
import oop.restaurante.modelo.Orden;
import oop.restaurante.modelo.TipoPlatillo;
import oop.restaurante.persistencia.GestorArchivos;

/**
 * Cola de órdenes pendientes; acceso sincronizado para evitar que dos cocineros
 * tomen el mismo platillo.
 */
public class ColaTrabajo {

    private final ArrayList<Orden> ordenesPendientes;
    private final GestorArchivos gestorArchivos;
    private final Object cerrojo = new Object();

    public ColaTrabajo(GestorArchivos gestorArchivos) {
        this.ordenesPendientes = new ArrayList<>();
        this.gestorArchivos = gestorArchivos;
    }

    public void encolarOrden(Orden orden) {
        if (orden == null) {
            throw new IllegalArgumentException("La orden no puede ser nula.");
        }
        if (orden.getItems().isEmpty()) {
            throw new IllegalArgumentException("La orden debe tener al menos un platillo.");
        }
        synchronized (cerrojo) {
            ordenesPendientes.add(orden);
            System.out.println("[COLA] Orden #" + orden.getId() + " agregada. Pendientes en cola: "
                    + ordenesPendientes.size());
        }
    }

    /**
     * Busca el primer platillo pendiente de la especialidad indicada y lo reserva.
     */
    public ItemOrden tomarPlatillo(TipoPlatillo especialidad, String cocinero, String instrumento) {
        synchronized (cerrojo) {
            for (Orden orden : ordenesPendientes) {
                for (ItemOrden item : orden.getItems()) {
                    if (item.estaPendiente() && item.getPlatillo().getTipo() == especialidad) {
                        item.marcarEnPreparacion(cocinero, instrumento);
                        return item;
                    }
                }
            }
        }
        return null;
    }

    public void notificarItemCompletado(ItemOrden item, Cocinero cocinero) {
        Orden ordenCompletada = null;
        synchronized (cerrojo) {
            Iterator<Orden> it = ordenesPendientes.iterator();
            while (it.hasNext()) {
                Orden orden = it.next();
                if (orden.getItems().contains(item) && orden.estaCompletada()) {
                    ordenCompletada = orden;
                    it.remove();
                    break;
                }
            }
        }
        if (ordenCompletada != null) {
            gestorArchivos.registrarVenta(ordenCompletada);
            System.out.println("[COLA] Orden #" + ordenCompletada.getId() + " completada. Ticket registrado.");
        }
    }

    public List<Orden> getOrdenesPendientes() {
        synchronized (cerrojo) {
            return Collections.unmodifiableList(new ArrayList<>(ordenesPendientes));
        }
    }

    public int cantidadPendientes() {
        synchronized (cerrojo) {
            return ordenesPendientes.size();
        }
    }
}
