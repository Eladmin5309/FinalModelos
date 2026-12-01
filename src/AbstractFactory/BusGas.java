package AbstractFactory;

public class BusGas implements Vehiculo {
    @Override
    public String describir() {
        return "Bus a gas natural de 80 pasajeros";
    }

    @Override
    public double autonomiaKm() {
        return 400.0;
    }
}