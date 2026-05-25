package oop.restaurante.modelo;

public class Parrilla extends Instrumento {

    private int temperaturaCelsius;

    public Parrilla(String nombre, int temperaturaCelsius) {
        super(nombre, TipoPlatillo.PLATO_FUERTE);
        setTemperaturaCelsius(temperaturaCelsius);
    }

    public int getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public final void setTemperaturaCelsius(int temperaturaCelsius) {
        if (temperaturaCelsius < 50 || temperaturaCelsius > 400) {
            throw new IllegalArgumentException("La temperatura de la parrilla debe estar entre 50 y 400 °C.");
        }
        this.temperaturaCelsius = temperaturaCelsius;
    }

    @Override
    public String toString() {
        return super.toString() + " @ " + temperaturaCelsius + "°C";
    }
}
