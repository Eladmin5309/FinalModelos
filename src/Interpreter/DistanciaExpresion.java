/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class DistanciaExpresion implements ExpresionTarifa {
    private final double valorPorKm;

    public DistanciaExpresion(double valorPorKm) {
        this.valorPorKm = valorPorKm;
    }

    @Override
    public double interpretar(ContextoTarifa contexto) {
        return contexto.getDistanciaKm() * valorPorKm;
    }
}
