package Observer;

import java.util.ArrayList;
import java.util.List;

public abstract class Sujeto {
    private final List<Observador> observadores = new ArrayList<>();

    public void suscribir(Observador observador) {
        observadores.add(observador);
    }

    public void desuscribir(Observador observador) {
        observadores.remove(observador);
    }

    protected void notificar(String ruta, int paradaActual) {
        // Se recorre una copia para que un observador pueda desuscribirse al ser notificado
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizar(ruta, paradaActual);
        }
    }
}
