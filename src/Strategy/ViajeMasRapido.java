package Strategy;

public class ViajeMasRapido implements EstrategiaViaje {
    private static final double velocidad_taxi_kmh = 30.0;

    @Override
    public String planificar(double distanciaKm) {
        int minutos = (int) Math.round(distanciaKm / velocidad_taxi_kmh * 60);
        double costo = 5500.0 + distanciaKm * 1400.0;
        return String.format("Mas rapido: Taxi directo | %d min | $%.2f", minutos, costo);
    }
}
