/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

import java.util.Stack;

public class HistorialDespachos {
    private final Stack<ItinerarioMemento> pilaEstados;

    public HistorialDespachos() {
        this.pilaEstados = new Stack<>();
    }

    public void guardarEstado(ItinerarioMemento memento) {
        pilaEstados.push(memento);
    }

    public ItinerarioMemento deshacerUltimoCambio() {
        if (!pilaEstados.isEmpty()) {
            return pilaEstados.pop();
        }
        return null;
    }

    public boolean hayEstadosGuardados() {
        return !pilaEstados.isEmpty();
    }

    public int cantidadPuntosControl() {
        return pilaEstados.size();
    }
}