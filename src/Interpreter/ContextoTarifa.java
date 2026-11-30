/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class ContextoTarifa {
    private final double distanciaKm;
    private final int tiempoMinutos;
    private final boolean esHoraPico;
    private final boolean esFestivo;

    public ContextoTarifa(double distanciaKm, int tiempoMinutos, boolean esHoraPico, boolean esFestivo) {
        this.distanciaKm = distanciaKm;
        this.tiempoMinutos = tiempoMinutos;
        this.esHoraPico = esHoraPico;
        this.esFestivo = esFestivo;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public int getTiempoMinutos() {
        return tiempoMinutos;
    }

    public boolean isEsHoraPico() {
        return esHoraPico;
    }

    public boolean isEsFestivo() {
        return esFestivo;
    }
}
