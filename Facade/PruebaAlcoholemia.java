package Facade;

public class PruebaAlcoholemia {
    public boolean aprobar(double gradoAlcohol) {
        return gradoAlcohol <= 0.0;   // tolerancia cero para conductores
    }
}
