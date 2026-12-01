package Command;

public class OrdenModoExpreso implements Orden {
    private final BusEnRuta bus;
    private boolean modoAnterior;

    public OrdenModoExpreso(BusEnRuta bus) {
        this.bus = bus;
    }

    @Override
    public void ejecutar() {
        modoAnterior = bus.isModoExpreso();   // se guarda para poder deshacer
        bus.setModoExpreso(true);
    }

    @Override
    public void deshacer() {
        bus.setModoExpreso(modoAnterior);
    }

    @Override
    public String descripcion() {
        return "Activar modo expreso";
    }
}
