package Composite;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteComposite {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteComposite() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== ITINERARIO DE VIAJE MULTIMODAL (COMPOSITE) ===");

        EtapaViaje conexionTroncal = new EtapaViaje("Conexion troncal");
        conexionTroncal.agregar(new Trayecto("Portal a Museo", "Bus troncal", 25, 3200));
        conexionTroncal.agregar(new Trayecto("Transbordo en estacion", "Caminando", 4, 0));
        conexionTroncal.agregar(new Trayecto("Museo a Universidad", "Bus alimentador", 10, 0));

        EtapaViaje viaje = new EtapaViaje("Viaje Casa - Universidad");
        viaje.agregar(new Trayecto("Casa a Portal", "Caminando", 8, 0));
        viaje.agregar(conexionTroncal);   // una etapa dentro de otra etapa

        vista.mostrarMensaje("Ingrese medio del ultimo tramo hasta el salon (ej. Bicicleta, sin espacios):");
        String medio = entrada.capturarDato();
        vista.mostrarMensaje("Ingrese minutos del ultimo tramo:");
        int minutos = Integer.parseInt(entrada.capturarDato());
        vista.mostrarMensaje("Ingrese costo del ultimo tramo:");
        double costo = Double.parseDouble(entrada.capturarDato());
        viaje.agregar(new Trayecto("Universidad a salon", medio, minutos, costo));

        vista.mostrarMensaje("\n--- Itinerario de Viaje Completo ---");
        vista.mostrarLista(viaje.detallar(""));

        vista.mostrarMensaje(String.format("\nSolo la conexion troncal: %d min | $%.2f",
                conexionTroncal.calcularMinutos(), conexionTroncal.calcularCosto()));
        vista.mostrarMensaje(String.format("Viaje total: %d min | $%.2f",
                viaje.calcularMinutos(), viaje.calcularCosto()));
    }
}
