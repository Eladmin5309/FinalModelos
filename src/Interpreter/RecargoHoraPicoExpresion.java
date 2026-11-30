/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class RecargoHoraPicoExpresion implements ExpresionTarifa {
    private final ExpresionTarifa expresionBase;
    private final double factorMultiplicador;

    public RecargoHoraPicoExpresion(ExpresionTarifa expresionBase, double factorMultiplicador) {
        this.expresionBase = expresionBase;
        this.factorMultiplicador = factorMultiplicador;
    }

    @Override
    public double interpretar(ContextoTarifa contexto) {
        double subtotal = expresionBase.interpretar(contexto);
        if (contexto.isEsHoraPico() || contexto.isEsFestivo()) {
            return subtotal * factorMultiplicador;
        }
        return subtotal;
    }
}