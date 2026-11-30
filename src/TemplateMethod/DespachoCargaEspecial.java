/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TemplateMethod;

public class DespachoCargaEspecial extends ProtocoloDespacho {

    @Override
    protected String asignarVehiculoYConductor() {
        return "[2. ASIGNACION] Camion Furgo-Carga (Placa: CRG-771) y tripulacion logistica asignados.";
    }

    @Override
    protected double calcularTarifaServicio(double distanciaKm) {
        return 25000.0 + (distanciaKm * 2800.0);
    }

    @Override
    protected String aplicarProtocolosAdicionales() {
        return "[3. PROTOCOLO EXTRA] Manifiesto de carga emitido, precinto digital activado y rastreo GPS prioritario.";
    }
}