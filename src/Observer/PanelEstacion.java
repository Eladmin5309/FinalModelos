package Observer;

import salida.Vista;

public class PanelEstacion implements Observador {
    private final int numeroParada;
    private final Vista vista;

    public PanelEstacion(int numeroParada, Vista vista) {
        this.numeroParada = numeroParada;
        this.vista = vista;
    }

    @Override
    public void actualizar(String ruta, int paradaActual) {
        int faltan = numeroParada - paradaActual;
        if (faltan > 0) {
            String paradas = (faltan == 1) ? " parada" : " paradas";
            vista.mostrarMensaje("  [Panel parada " + numeroParada + "] " + ruta + " a " + faltan + paradas);
        } else if (faltan == 0) {
            vista.mostrarMensaje("  [Panel parada " + numeroParada + "] " + ruta + " en plataforma");
        }
    }
}
