package AbstractFactory;

public class CargadorElectrico implements PuntoAbastecimiento {
    @Override
    public String describir() {
        return "Cargador electrico rapido en patio";
    }

    @Override
    public int minutosPorRecarga() {
        return 90;
    }
}
