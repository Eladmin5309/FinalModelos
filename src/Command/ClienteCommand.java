package Command;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteCommand {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteCommand() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CONSOLA DE DESPACHO REMOTO DE BUSES (COMMAND) ===");
        vista.mostrarMensaje("Ingrese placa del bus a controlar:");
        BusEnRuta bus = new BusEnRuta(entrada.capturarDato());
        ConsolaDespacho consola = new ConsolaDespacho();
        vista.mostrarMensaje("Estado inicial: " + bus.estado());

        String opcion = "";
        while (!opcion.equals("4")) {
            vista.mostrarMensaje("\nSeleccione orden (1: Modo expreso, 2: Desviar ruta, 3: Deshacer ultima, 4: Terminar):");
            opcion = entrada.capturarDato();
            switch (opcion) {
                case "1":
                    vista.mostrarMensaje(consola.enviar(new OrdenModoExpreso(bus)));
                    break;
                case "2":
                    vista.mostrarMensaje("Ingrese via del desvio:");
                    vista.mostrarMensaje(consola.enviar(new OrdenDesvio(bus, entrada.capturarDato())));
                    break;
                case "3":
                    vista.mostrarMensaje(consola.deshacerUltima());
                    break;
                case "4":
                    vista.mostrarMensaje("--- Fin de la sesion ---");
                    break;
                default:
                    vista.mostrarMensaje("Opcion invalida.");
                    break;
            }
            if (!opcion.equals("4")) {
                vista.mostrarMensaje("Estado actual: " + bus.estado());
            }
        }
    }
}
