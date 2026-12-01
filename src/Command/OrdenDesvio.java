package Command;

public class OrdenDesvio implements Orden {
    private final BusEnRuta bus;
    private final String via;
    private String desvioAnterior;

    public OrdenDesvio(BusEnRuta bus, String via) {
        this.bus = bus;
        this.via = via;
    }

    @Override
    public void ejecutar() {
        desvioAnterior = bus.getDesvio();
        bus.desviarPor(via);
    }

    @Override
    public void deshacer() {
        bus.desviarPor(desvioAnterior);
    }

    @Override
    public String descripcion() {
        return "Desviar por " + via;
    }
}
