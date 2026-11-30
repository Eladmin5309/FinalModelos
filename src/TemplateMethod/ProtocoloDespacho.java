/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TemplateMethod;

public abstract class ProtocoloDespacho {

    // Metodo Plantilla (final para preservar el orden inmutable del algoritmo)
    public final String ejecutarDespacho(String origen, String destino, double distanciaKm) {
        StringBuilder registro = new StringBuilder();
        registro.append(validarDisponibilidad(origen, destino)).append("\n");

        String asignacion = asignarVehiculoYConductor();
        registro.append(asignacion).append("\n");

        double tarifa = calcularTarifaServicio(distanciaKm);
        String protocoloExtra = aplicarProtocolosAdicionales();
        if (!protocoloExtra.isEmpty()) {
            registro.append(protocoloExtra).append("\n");
        }

        registro.append(generarComprobante(asignacion, tarifa));
        return registro.toString();
    }

    // Paso comun invariante
    protected String validarDisponibilidad(String origen, String destino) {
        return "[1. VALIDACION] Corredor verificado: " + origen + " -> " + destino + " sin bloqueos viales.";
    }

    // Pasos primitivos abstractos que cada subclase implementa segun su modalidad
    protected abstract String asignarVehiculoYConductor();
    protected abstract double calcularTarifaServicio(double distanciaKm);

    // Hook (gancho opcional con comportamiento por defecto)
    protected String aplicarProtocolosAdicionales() {
        return "";
    }

    // Paso final comun
    protected String generarComprobante(String detalleAsignacion, double tarifaTotal) {
        return String.format("[4. LIQUIDACION] Servicio confirmado | Total a cobrar: $%.2f", tarifaTotal);
    }
}