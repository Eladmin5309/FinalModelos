package AbstractFactory;

public class SurtidorGas implements PuntoAbastecimiento {
    @Override
    public String describir() {
        return "Surtidor de gas natural vehicular";
    }

    @Override
    public int minutosPorRecarga() {
        return 15;
    }
}
