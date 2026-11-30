package Mediator;

import java.util.LinkedList;
import java.util.Queue;

// Coordina los andenes: decide quien entra, quien espera y que se anuncia
public class CentralAndenes implements MediadorPortal {
    private final Bus[] andenes;
    private final Queue<Bus> enEspera = new LinkedList<>();
    private PantallaPasajeros pantalla;

    public CentralAndenes(int totalAndenes) {
        this.andenes = new Bus[totalAndenes];
    }

    public void registrarPantalla(PantallaPasajeros pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public void solicitarAnden(Bus bus) {
        int libre = buscarAnden(null);
        if (libre == -1) {
            enEspera.add(bus);
            bus.recibirIndicacion("Portal lleno, espere en la cola (posicion " + enEspera.size() + ")");
            pantalla.anunciar("Bus " + bus.getPlaca() + " en espera de anden");
        } else {
            asignar(bus, libre);
        }
    }

    @Override
    public void notificarSalida(Bus bus) {
        int anden = buscarAnden(bus);
        if (anden == -1) {
            bus.recibirIndicacion("No esta ocupando ningun anden");
            return;
        }
        andenes[anden] = null;
        pantalla.anunciar("Bus " + bus.getPlaca() + " salio del anden " + (anden + 1));

        Bus siguiente = enEspera.poll();
        if (siguiente != null) {
            asignar(siguiente, anden);   // el bus que esperaba entra sin hablar con el que salio
        }
    }

    private void asignar(Bus bus, int anden) {
        andenes[anden] = bus;
        bus.recibirIndicacion("Ingrese al anden " + (anden + 1));
        pantalla.anunciar("Bus " + bus.getPlaca() + " abordando en anden " + (anden + 1));
    }

    private int buscarAnden(Bus bus) {
        for (int i = 0; i < andenes.length; i++) {
            if (andenes[i] == bus) {
                return i;
            }
        }
        return -1;
    }
}
