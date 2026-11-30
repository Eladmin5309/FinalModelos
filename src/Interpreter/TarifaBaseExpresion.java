/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class TarifaBaseExpresion implements ExpresionTarifa {
    private final double valorFijo;

    public TarifaBaseExpresion(double valorFijo) {
        this.valorFijo = valorFijo;
    }

    @Override
    public double interpretar(ContextoTarifa contexto) {
        return valorFijo;
    }
}