package Observer;

import salida.Vista;

public class PasajeroApp implements Observador {
    private final String nombre;
    private final int paradaEspera;
    private final Sujeto bus;
    private final Vista vista;

    public PasajeroApp(String nombre, int paradaEspera, Sujeto bus, Vista vista) {
        this.nombre = nombre;
        this.paradaEspera = paradaEspera;
        this.bus = bus;
        this.vista = vista;
    }

    @Override
    public void actualizar(String ruta, int paradaActual) {
        int faltan = paradaEspera - paradaActual;
        if (faltan == 2) {
            vista.mostrarMensaje("  [App de " + nombre + "] La ruta " + ruta + " esta a 2 paradas.");
        } else if (faltan == 1) {
            vista.mostrarMensaje("  [App de " + nombre + "] La ruta " + ruta + " llega en la proxima parada.");
        } else if (faltan == 0) {
            vista.mostrarMensaje("  [App de " + nombre + "] Abordo la ruta " + ruta + ". Alertas desactivadas.");
            bus.desuscribir(this);
        }
    }
}
