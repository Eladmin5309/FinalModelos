package Strategy;

import entrada.Entrada;
import entrada.EntradaConsola;
import java.util.List;
import salida.Vista;
import salida.VistaConsola;

public class ClienteStrategy {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteStrategy() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== PLANIFICADOR DE VIAJES SEGUN PREFERENCIA (STRATEGY) ===");
        vista.mostrarMensaje("Ingrese distancia del viaje en km:");
        double km = Double.parseDouble(entrada.capturarDato());

        vista.mostrarMensaje("Seleccione su preferencia (1: Mas rapido, 2: Mas economico, 3: Mas ecologico):");
        List<EstrategiaViaje> estrategias = List.of(
                new ViajeMasRapido(), new ViajeMasEconomico(), new ViajeMasEcologico());
        int opcion = Integer.parseInt(entrada.capturarDato());
        int indice = (opcion >= 1 && opcion <= 3) ? opcion - 1 : 1;

        PlanificadorViaje planificador = new PlanificadorViaje(estrategias.get(indice));
        vista.mostrarMensaje("\n--- Plan Recomendado ---");
        vista.mostrarMensaje(planificador.planificar(km));

        vista.mostrarMensaje("\n--- Comparacion con las demas opciones ---");
        for (EstrategiaViaje estrategia : estrategias) {
            planificador.setEstrategia(estrategia);   // mismo planificador, distinto algoritmo
            vista.mostrarMensaje(planificador.planificar(km));
        }
    }
}
