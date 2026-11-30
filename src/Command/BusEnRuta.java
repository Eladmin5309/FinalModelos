package Command;

// Bus que recibe las ordenes; es quien realmente cambia su forma de operar
public class BusEnRuta {
    private final String placa;
    private boolean modoExpreso;
    private String desvio;

    public BusEnRuta(String placa) {
        this.placa = placa;
        this.modoExpreso = false;
        this.desvio = "Ninguno";
    }

    public boolean isModoExpreso() {
        return modoExpreso;
    }

    public void setModoExpreso(boolean modoExpreso) {
        this.modoExpreso = modoExpreso;
    }

    public String getDesvio() {
        return desvio;
    }

    public void desviarPor(String via) {
        this.desvio = via;
    }

    public String estado() {
        return String.format("Bus %s | Modo: %s | Desvio: %s",
                placa, modoExpreso ? "Expreso" : "Normal", desvio);
    }
}
