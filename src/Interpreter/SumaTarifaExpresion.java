/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

public class SumaTarifaExpresion implements ExpresionTarifa {
    private final ExpresionTarifa izquierda;
    private final ExpresionTarifa derecha;

    public SumaTarifaExpresion(ExpresionTarifa izquierda, ExpresionTarifa derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public double interpretar(ContextoTarifa contexto) {
        return izquierda.interpretar(contexto) + derecha.interpretar(contexto);
    }
}