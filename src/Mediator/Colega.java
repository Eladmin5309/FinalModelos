package Mediator;

import salida.Vista;

// Cada colega solo conoce al mediador, nunca a los otros colegas
public abstract class Colega {
    protected final MediadorPortal mediador;
    protected final Vista vista;

    protected Colega(MediadorPortal mediador, Vista vista) {
        this.mediador = mediador;
        this.vista = vista;
    }
}
