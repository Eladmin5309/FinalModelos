package Proxy;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteProxy {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteProxy() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CONTROL SEGURO DE PUERTAS DEL BUS (PROXY) ===");
        vista.mostrarMensaje("Ingrese placa del bus:");
        ProxyPuertasSeguras puertas = new ProxyPuertasSeguras(new PuertasBus(entrada.capturarDato()));

        while (true) {
            vista.mostrarMensaje("\nIngrese velocidad actual en km/h (-1 para terminar):");
            int velocidad = Integer.parseInt(entrada.capturarDato());
            if (velocidad < 0) {
                break;
            }
            puertas.actualizarVelocidad(velocidad);

            // El conductor pide abrir igual que siempre; el proxy decide si llega a las puertas reales
            String resultado = puertas.abrirPuertas();
            vista.mostrarMensaje(resultado);
            if (!resultado.startsWith("BLOQUEADO")) {
                vista.mostrarMensaje(puertas.cerrarPuertas());
            }
        }
        vista.mostrarMensaje("--- Intentos de apertura bloqueados por seguridad: "
                + puertas.getIntentosBloqueados() + " ---");
    }
}
