package Observer;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteObserver {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteObserver() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== ALERTAS DE LLEGADA EN TIEMPO REAL (OBSERVER) ===");
        vista.mostrarMensaje("Ingrese codigo de la ruta a seguir (sin espacios):");
        BusEnSeguimiento bus = new BusEnSeguimiento(entrada.capturarDato());

        vista.mostrarMensaje("Ingrese parada donde espera la persona 1 (numero):");
        int paradaP1 = Integer.parseInt(entrada.capturarDato());
        vista.mostrarMensaje("Ingrese parada donde espera la persona 2 (numero):");
        int paradaP2 = Integer.parseInt(entrada.capturarDato());

        int ultimaParada = Math.max(paradaP1, paradaP1);
        bus.suscribir(new PasajeroApp("Persona 1", paradaP1, bus, vista));
        bus.suscribir(new PasajeroApp("Persona 2", paradaP2, bus, vista));
        bus.suscribir(new PanelEstacion(ultimaParada, vista));

        for (int parada = 1; parada <= ultimaParada; parada++) {
            vista.mostrarMensaje("\n--- El bus llega a la parada " + parada + " ---");
            bus.avanzarParada();
        }
    }
}
