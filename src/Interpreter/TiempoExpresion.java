/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class TiempoExpresion implements ExpresionTarifa {
    private final double valorPorMinuto;

    public TiempoExpresion(double valorPorMinuto) {
        this.valorPorMinuto = valorPorMinuto;
    }

    @Override
    public double interpretar(ContextoTarifa contexto) {
        return contexto.getTiempoMinutos() * valorPorMinuto;
    }
}
