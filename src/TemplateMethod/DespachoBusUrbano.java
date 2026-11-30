/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TemplateMethod;

public class DespachoBusUrbano extends ProtocoloDespacho {

    @Override
    protected String asignarVehiculoYConductor() {
        return "[2. ASIGNACION] Bus Padron Urbano (Placa: BUS-402) y operador de ruta troncal asignados.";
    }

    @Override
    protected double calcularTarifaServicio(double distanciaKm) {
        // Tarifa plana integrada del sistema urbano
        return 3100.0;
    }
}