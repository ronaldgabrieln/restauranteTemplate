package oop.restaurante.negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import oop.restaurante.modelo.Platillo;

/**
 * Menú dinámico del restaurante (ArrayList).
 */
public class MenuRestaurante {

    private final ArrayList<Platillo> platillos;

    public MenuRestaurante() {
        this.platillos = new ArrayList<>();
    }

    public void establecerPlatillos(List<Platillo> lista) {
        platillos.clear();
        if (lista != null) {
            platillos.addAll(lista);
        }
    }

    public void agregarPlatillo(Platillo platillo) {
        if (platillo == null) {
            throw new IllegalArgumentException("No se puede agregar un platillo nulo.");
        }
        platillos.add(platillo);
    }

    public List<Platillo> getPlatillos() {
        return Collections.unmodifiableList(platillos);
    }

    public Platillo obtenerPorIndice(int indice) {
        if (indice < 0 || indice >= platillos.size()) {
            throw new IndexOutOfBoundsException("Índice de platillo inválido: " + indice);
        }
        return platillos.get(indice);
    }

    public boolean estaVacio() {
        return platillos.isEmpty();
    }

    public String mostrarMenuNumerado() {
        if (platillos.isEmpty()) {
            return "El menú está vacío.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- MENÚ DEL RESTAURANTE ---\n");
        for (int i = 0; i < platillos.size(); i++) {
            sb.append(String.format("%2d. %s%n", i + 1, platillos.get(i)));
        }
        sb.append("----------------------------\n");
        return sb.toString();
    }
}
