/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

public class PlanificadorDespacho {
    private String rutaActiva;
    private String paradaActual;
    private double tarifaAcumulada;
    private String estadoDespacho;

    public PlanificadorDespacho(String rutaActiva, String paradaActual, double tarifaAcumulada, String estadoDespacho) {
        this.rutaActiva = rutaActiva;
        this.paradaActual = paradaActual;
        this.tarifaAcumulada = tarifaAcumulada;
        this.estadoDespacho = estadoDespacho;
    }

    public void modificarItinerario(String nuevaRuta, String nuevaParada, double nuevaTarifa, String nuevoEstado) {
        this.rutaActiva = nuevaRuta;
        this.paradaActual = nuevaParada;
        this.tarifaAcumulada = nuevaTarifa;
        this.estadoDespacho = nuevoEstado;
    }

    public ItinerarioMemento guardarInstantanea() {
        return new ItinerarioMemento(rutaActiva, paradaActual, tarifaAcumulada, estadoDespacho);
    }

    public void restaurarInstantanea(ItinerarioMemento memento) {
        if (memento != null) {
            this.rutaActiva = memento.getRutaActiva();
            this.paradaActual = memento.getParadaActual();
            this.tarifaAcumulada = memento.getTarifaAcumulada();
            this.estadoDespacho = memento.getEstadoDespacho();
        }
    }

    public String obtenerResumenActual() {
        return String.format(
                "Ruta: %s | Ultima Parada: %s | Tarifa Acumulada: $%.2f | Estado: %s",
                rutaActiva, paradaActual, tarifaAcumulada, estadoDespacho
        );
    }
}
