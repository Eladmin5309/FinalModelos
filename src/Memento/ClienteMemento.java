/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteMemento {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteMemento() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CONTROL DE CAMBIOS Y REVERSION DE ITINERARIOS (MEMENTO) ===");

        PlanificadorDespacho planificador = new PlanificadorDespacho(
                "Corredor_Norte_A1", "Portal_Norte", 3100.0, "Programado"
        );
        HistorialDespachos historial = new HistorialDespachos();

        boolean continuar = true;
        while (continuar) {
            vista.mostrarMensaje("\n[ESTADO ACTUAL DEL DESPACHO]");
            vista.mostrarMensaje(planificador.obtenerResumenActual());
            vista.mostrarMensaje("Puntos de control almacenados: " + historial.cantidadPuntosControl());

            vista.mostrarMensaje("\nSeleccione una accion (1: Guardar punto de control, 2: Modificar ruta/tarifa, 3: Deshacer ultimo cambio, 4: Salir):");
            String opcion = entrada.capturarDatoRango(1, 4);

            if ("ERROR".equals(opcion)) {
                vista.mostrarMensaje("Entrada invalida. Finalizando simulacion.");
                break;
            }

            switch (opcion) {
                case "1":
                    historial.guardarEstado(planificador.guardarInstantanea());
                    vista.mostrarMensaje("-> Punto de control guardado correctamente en el historial.");
                    break;
                case "2":
                    vista.mostrarMensaje("Ingrese nueva ruta (sin espacios):");
                    String ruta = entrada.capturarDato();
                    vista.mostrarMensaje("Ingrese nueva parada de control (sin espacios):");
                    String parada = entrada.capturarDato();
                    vista.mostrarMensaje("Ingrese nueva tarifa acumulada:");
                    double tarifa = Double.parseDouble(entrada.capturarDato());
                    vista.mostrarMensaje("Ingrese nuevo estado operativo (ej. Desviado, EnRuta, Retrasado):");
                    String estado = entrada.capturarDato();

                    planificador.modificarItinerario(ruta, parada, tarifa, estado);
                    vista.mostrarMensaje("-> Itinerario actualizado.");
                    break;
                case "3":
                    if (historial.hayEstadosGuardados()) {
                        ItinerarioMemento anterior = historial.deshacerUltimoCambio();
                        planificador.restaurarInstantanea(anterior);
                        vista.mostrarMensaje("-> Estado restaurado al punto de control anterior.");
                    } else {
                        vista.mostrarMensaje("-> No hay puntos de control disponibles para restaurar.");
                    }
                    break;
                case "4":
                    continuar = false;
                    vista.mostrarMensaje("Cerrando modulo de planificacion.");
                    break;
            }
        }
    }
}