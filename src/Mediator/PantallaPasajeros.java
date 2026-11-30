package Mediator;

import salida.Vista;

public class PantallaPasajeros extends Colega {

    public PantallaPasajeros(MediadorPortal mediador, Vista vista) {
        super(mediador, vista);
    }

    public void anunciar(String aviso) {
        vista.mostrarMensaje("  [Pantalla] " + aviso);
    }
}
