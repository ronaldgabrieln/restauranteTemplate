package oop.restaurante.modelo;

/**
 * Equipo de cocina; cada subtipo está asociado a una especialidad.
 */
public abstract class Instrumento {

    private String nombre;
    private final TipoPlatillo especialidadCompatible;

    protected Instrumento(String nombre, TipoPlatillo especialidadCompatible) {
        setNombre(nombre);
        if (especialidadCompatible == null) {
            throw new IllegalArgumentException("La especialidad compatible no puede ser nula.");
        }
        this.especialidadCompatible = especialidadCompatible;
    }

    public String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del instrumento es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public TipoPlatillo getEspecialidadCompatible() {
        return especialidadCompatible;
    }

    public boolean esCompatibleCon(TipoPlatillo tipo) {
        return especialidadCompatible == tipo;
    }

    @Override
    public String toString() {
        return nombre + " (" + especialidadCompatible + ")";
    }
}
