package AbstractFactory;

public class BusElectrico implements Vehiculo {
    @Override
    public String describir() {
        return "Bus electrico de 80 pasajeros";
    }

    @Override
    public double autonomiaKm() {
        return 250.0;
    }
}
