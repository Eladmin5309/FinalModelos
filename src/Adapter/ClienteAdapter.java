package Adapter;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteAdapter {
    private static final double TARIFA_PASAJE = 3200.0;

    private final Entrada entrada;
    private final Vista vista;

    public ClienteAdapter() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== VALIDADOR DE PASAJES CON FONDOS DE TURISTA (ADAPTER) ===");
        vista.mostrarMensaje("Ingrese saldo deL turista en dolares:");
        double saldoDolares = Double.parseDouble(entrada.capturarDato());

        vista.mostrarMensaje("Ingrese cuantos viajes desea pagar:");
        int viajes = Integer.parseInt(entrada.capturarDato());

        // El validador trabaja con MedioPago, sin saber que detras hay una fondo en dolares
        MedioPago medioPago = new AdaptadorBilleteraTurista(new BilleteraTurista(saldoDolares));
        vista.mostrarMensaje("Saldo inicial: " + medioPago.consultarSaldo());

        vista.mostrarMensaje("\n--- Validacion de Pasajes ---");
        for (int i = 1; i <= viajes; i++) {
            boolean aprobado = medioPago.pagarPasaje(TARIFA_PASAJE);
            String resultado = aprobado ? "APROBADO" : "RECHAZADO por saldo insuficiente";
            vista.mostrarMensaje(String.format("Viaje #%d: pasaje de $%.2f %s", i, TARIFA_PASAJE, resultado));
        }
        vista.mostrarMensaje("Saldo final: " + medioPago.consultarSaldo());
    }
}
