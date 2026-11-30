/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TemplateMethod;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteTemplateMethod {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteTemplateMethod() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== ESTANDARIZACION DE PROCESOS DE DESPACHO (TEMPLATE METHOD) ===");
        vista.mostrarMensaje("Seleccione modalidad de despacho (1: Bus Urbano, 2: Taxi Ejecutivo, 3: Carga Especial):");
        String opcion = entrada.capturarDatoRango(1, 3);

        if ("ERROR".equals(opcion)) {
            vista.mostrarMensaje("Opcion invalida. Se cancela el despacho.");
            return;
        }

        vista.mostrarMensaje("Ingrese punto de origen (sin espacios):");
        String origen = entrada.capturarDato();

        vista.mostrarMensaje("Ingrese punto de destino (sin espacios):");
        String destino = entrada.capturarDato();

        vista.mostrarMensaje("Ingrese distancia estimada del recorrido en km:");
        double km = Double.parseDouble(entrada.capturarDato());

        ProtocoloDespacho protocolo;
        switch (opcion) {
            case "1":
                protocolo = new DespachoBusUrbano();
                break;
            case "2":
                protocolo = new DespachoTaxiEjecutivo();
                break;
            default:
                protocolo = new DespachoCargaEspecial();
                break;
        }

        vista.mostrarMensaje("\n--- Ejecucion del Algoritmo Plantilla ---");
        String resultado = protocolo.ejecutarDespacho(origen, destino, km);
        vista.mostrarMensaje(resultado);
    }
}
