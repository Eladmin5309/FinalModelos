package Proxy;

// Mecanismo real de las puertas: abre y cierra sin hacer ninguna revision
public class PuertasBus implements ControlPuertas {
    private final String placa;

    public PuertasBus(String placa) {
        this.placa = placa;
    }

    @Override
    public String abrirPuertas() {
        return "Puertas del bus " + placa + " ABIERTAS";
    }

    @Override
    public String cerrarPuertas() {
        return "Puertas del bus " + placa + " CERRADAS";
    }
}
