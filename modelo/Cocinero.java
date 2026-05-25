package oop.restaurante.modelo;

import oop.restaurante.negocio.ColaTrabajo;

/**
 * Empleado de cocina que revisa la cola y prepara platillos de su especialidad
 * usando un único instrumento asignado.
 */
public abstract class Cocinero extends Thread {

    private final String nombre;
    private final TipoPlatillo especialidad;
    private final Instrumento instrumento;
    private final ColaTrabajo cola;
    private volatile boolean activo = true;

    protected Cocinero(String nombre, TipoPlatillo especialidad, Instrumento instrumento, ColaTrabajo cola) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del cocinero es obligatorio.");
        }
        if (especialidad == null) {
            throw new IllegalArgumentException("La especialidad no puede ser nula.");
        }
        if (instrumento == null) {
            throw new IllegalArgumentException("El cocinero debe tener un instrumento asignado.");
        }
        if (cola == null) {
            throw new IllegalArgumentException("La cola de trabajo no puede ser nula.");
        }
        if (!instrumento.esCompatibleCon(especialidad)) {
            throw new IllegalArgumentException(
                    "El instrumento " + instrumento.getNombre() + " no es compatible con " + especialidad);
        }
        this.nombre = nombre.trim();
        this.especialidad = especialidad;
        this.instrumento = instrumento;
        this.cola = cola;
        super.setName(this.nombre);
        setDaemon(true);
    }

    public String getNombreCocinero() {
        return nombre;
    }

    public TipoPlatillo getEspecialidad() {
        return especialidad;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void detener() {
        activo = false;
        interrupt();
    }

    @Override
    public void run() {
        while (activo) {
            try {
                ItemOrden item = cola.tomarPlatillo(especialidad, nombre, instrumento.toString());
                if (item != null) {
                    preparar(item);
                    cola.notificarItemCompletado(item, this);
                } else {
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {
                if (!activo) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    private void preparar(ItemOrden item) throws InterruptedException {
        Platillo p = item.getPlatillo();
        System.out.printf("[COCINA] %s prepara \"%s\" con %s (%d s)%n",
                nombre, p.getNombre(), instrumento.getNombre(), p.getTiempoPreparacionSegundos());
        Thread.sleep(p.getTiempoPreparacionSegundos() * 1000L);
        item.marcarCompletado();
        System.out.printf("[COCINA] %s terminó \"%s\"%n", nombre, p.getNombre());
    }

    @Override
    public String toString() {
        return nombre + " - " + getClass().getSimpleName() + " | " + instrumento;
    }
}
