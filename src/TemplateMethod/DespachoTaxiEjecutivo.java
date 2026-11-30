/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TemplateMethod;

public class DespachoTaxiEjecutivo extends ProtocoloDespacho {

    @Override
    protected String asignarVehiculoYConductor() {
        return "[2. ASIGNACION] Vehiculo Sedan Ejecutivo (Placa: TAX-918) y conductor certificado asignados.";
    }

    @Override
    protected double calcularTarifaServicio(double distanciaKm) {
        return 5500.0 + (distanciaKm * 1450.0);
    }

    @Override
    protected String aplicarProtocolosAdicionales() {
        return "[3. PROTOCOLO EXTRA] Notificacion SMS enviada al pasajero con datos del conductor y PIN de abordaje.";
    }
}
