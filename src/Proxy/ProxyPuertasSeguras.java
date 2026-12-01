package Proxy;

// Protege el acceso a las puertas reales: solo deja abrir con el bus detenido
public class ProxyPuertasSeguras implements ControlPuertas {
    private final ControlPuertas puertasReales;
    private int velocidadKmH;
    private int intentosBloqueados;

    public ProxyPuertasSeguras(ControlPuertas puertasReales) {
        this.puertasReales = puertasReales;
    }

    public void actualizarVelocidad(int velocidadKmH) {
        this.velocidadKmH = velocidadKmH;
    }

    @Override
    public String abrirPuertas() {
        if (velocidadKmH > 0) {
            intentosBloqueados++;
            return "BLOQUEADO: no se pueden abrir las puertas a " + velocidadKmH + " km/h";
        }
        return puertasReales.abrirPuertas();
    }

    @Override
    public String cerrarPuertas() {
        return puertasReales.cerrarPuertas();
    }

    public int getIntentosBloqueados() {
        return intentosBloqueados;
    }
}
