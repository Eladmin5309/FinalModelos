package Mediator;

import salida.Vista;

public class Bus extends Colega {
    private final String placa;

    public Bus(String placa, MediadorPortal mediador, Vista vista) {
        super(mediador, vista);
        this.placa = placa;
    }

    public void llegar() {
        mediador.solicitarAnden(this);
    }

    public void salir() {
        mediador.notificarSalida(this);
    }

    public void recibirIndicacion(String indicacion) {
        vista.mostrarMensaje("  [Bus " + placa + "] " + indicacion);
    }

    public String getPlaca() {
        return placa;
    }
}
