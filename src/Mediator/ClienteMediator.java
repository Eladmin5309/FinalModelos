package Mediator;

import entrada.Entrada;
import entrada.EntradaConsola;
import java.util.HashMap;
import java.util.Map;
import salida.Vista;
import salida.VistaConsola;

public class ClienteMediator {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteMediator() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CENTRAL DE ANDENES DE UN PORTAL (MEDIATOR) ===");
        vista.mostrarMensaje("Ingrese cantidad de andenes del portal:");
        CentralAndenes central = new CentralAndenes(Integer.parseInt(entrada.capturarDato()));
        central.registrarPantalla(new PantallaPasajeros(central, vista));

        Map<String, Bus> buses = new HashMap<>();
        while (true) {
            vista.mostrarMensaje("\nIngrese evento (L: llegada de bus, S: salida de bus, F: fin):");
            String evento = entrada.capturarDato().toUpperCase();
            if (evento.equals("F")) {
                break;
            }
            vista.mostrarMensaje("Ingrese placa del bus:");
            String placa = entrada.capturarDato();

            if (evento.equals("L")) {
                Bus bus = new Bus(placa, central, vista);
                buses.put(placa, bus);
                bus.llegar();
            } else if (evento.equals("S") && buses.containsKey(placa)) {
                buses.get(placa).salir();
            } else {
                vista.mostrarMensaje("Evento o placa no valida.");
            }
        }
        vista.mostrarMensaje("--- Fin de la operacion del portal ---");
    }
}
