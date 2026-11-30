/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

public class ItinerarioMemento {
    private final String rutaActiva;
    private final String paradaActual;
    private final double tarifaAcumulada;
    private final String estadoDespacho;

    public ItinerarioMemento(String rutaActiva, String paradaActual, double tarifaAcumulada, String estadoDespacho) {
        this.rutaActiva = rutaActiva;
        this.paradaActual = paradaActual;
        this.tarifaAcumulada = tarifaAcumulada;
        this.estadoDespacho = estadoDespacho;
    }

    // Visibilidad de paquete para que solo el Originador (PlanificadorDespacho) lea el estado interno
    String getRutaActiva() {
        return rutaActiva;
    }

    String getParadaActual() {
        return paradaActual;
    }

    double getTarifaAcumulada() {
        return tarifaAcumulada;
    }

    String getEstadoDespacho() {
        return estadoDespacho;
    }
}
