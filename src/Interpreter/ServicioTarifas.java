/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpreter;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ServicioTarifas {
    private final Entrada entrada;
    private final Vista vista;

    public ServicioTarifas() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    private ExpresionTarifa construirArbolRegla(String opcionRegla) {
        switch (opcionRegla) {
            case "1":
                // Regla Urbana Estandar: BASE(4500) + DISTANCIA(1200/km) + TIEMPO(200/min)
                ExpresionTarifa baseUrbana = new TarifaBaseExpresion(4500.0);
                ExpresionTarifa distUrbana = new DistanciaExpresion(1200.0);
                ExpresionTarifa tiempoUrbano = new TiempoExpresion(200.0);
                return new SumaTarifaExpresion(new SumaTarifaExpresion(baseUrbana, distUrbana), tiempoUrbano);

            case "2":
                // Regla Dinamica con Hora Pico/Festivo: (BASE(5500) + DISTANCIA(1400/km) + TIEMPO(250/min)) * 1.25 si aplica
                ExpresionTarifa subtotalDinamico = new SumaTarifaExpresion(
                        new SumaTarifaExpresion(new TarifaBaseExpresion(5500.0), new DistanciaExpresion(1400.0)),
                        new TiempoExpresion(250.0)
                );
                return new RecargoHoraPicoExpresion(subtotalDinamico, 1.25);

            default:
                // Regla Aeropuerto / Intermunicipal: BASE(12000) + DISTANCIA(1800/km)
                return new SumaTarifaExpresion(new TarifaBaseExpresion(12000.0), new DistanciaExpresion(1800.0));
        }
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== MOTOR DE REGLAS TARIFARIAS DSL (INTERPRETER) ===");
        vista.mostrarMensaje("Seleccione formula tarifaria a interpretar:");
        vista.mostrarMensaje("1: Regla Urbana Estandar [BASE + KM + MIN]");
        vista.mostrarMensaje("2: Regla Dinamica con Recargo [(BASE + KM + MIN) * FACTOR_PICO]");
        vista.mostrarMensaje("3: Regla Corredor Aeropuerto [BASE_ESPECIAL + KM]");

        String opcionRegla = entrada.capturarDatoRango(1, 3);
        if ("ERROR".equals(opcionRegla)) {
            vista.mostrarMensaje("Opcion invalida. Se cancela la evaluacion.");
            return;
        }

        vista.mostrarMensaje("Ingrese distancia del recorrido en km:");
        double km = Double.parseDouble(entrada.capturarDato());

        vista.mostrarMensaje("Ingrese duracion estimada del viaje en minutos:");
        int minutos = Integer.parseInt(entrada.capturarDato());

        vista.mostrarMensaje("¿El viaje se realiza en hora pico? (1: Si, 2: No):");
        String opPico = entrada.capturarDatoRango(1, 2);
        boolean esHoraPico = "1".equals(opPico);

        vista.mostrarMensaje("¿El viaje se realiza en dia festivo o nocturno? (1: Si, 2: No):");
        String opFestivo = entrada.capturarDatoRango(1, 2);
        boolean esFestivo = "1".equals(opFestivo);

        ContextoTarifa contexto = new ContextoTarifa(km, minutos, esHoraPico, esFestivo);
        ExpresionTarifa arbolSintactico = construirArbolRegla(opcionRegla);

        double tarifaCalculada = arbolSintactico.interpretar(contexto);

        vista.mostrarMensaje("\n--- Resultado de Interpretacion de Regla ---");
        vista.mostrarMensaje(String.format("Parametros: %.1f km | %d min | Hora Pico: %s | Festivo: %s",
                km, minutos, (esHoraPico ? "Si" : "No"), (esFestivo ? "Si" : "No")));
        vista.mostrarMensaje(String.format("Tarifa Total Interpretada: $%.2f", tarifaCalculada));
    }
}