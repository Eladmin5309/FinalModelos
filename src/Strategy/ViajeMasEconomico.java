package Strategy;

public class ViajeMasEconomico implements EstrategiaViaje {
    private static final double velocidad_bus_kmh = 18.0;
    private static final int espera_minutos = 10;

    @Override
    public String planificar(double distanciaKm) {
        int minutos = (int) Math.round(distanciaKm / velocidad_bus_kmh * 60) + espera_minutos;
        return String.format("Mas economico: Bus con transbordo | %d min | $%.2f", minutos, 3200.0);
    }
}
