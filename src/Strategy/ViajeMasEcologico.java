package Strategy;

public class ViajeMasEcologico implements EstrategiaViaje {
    private static final double velocidad_bici_kmh = 15.0;
    private static final double velodicad_metro_kmh = 35.0;
    private static final double max_km_bici = 5.0;

    @Override
    public String planificar(double distanciaKm) {
        if (distanciaKm <= max_km_bici) {
            int minutos = (int) Math.round(distanciaKm / velocidad_bici_kmh * 60);
            return String.format("Mas ecologico: Bicicleta todo el trayecto | %d min | $%.2f", minutos, 0.0);
        }
        // Tramo corto en bicicleta y el resto en metro
        double kmMetro = distanciaKm - 3.0;
        int minutos = (int) Math.round(3.0 / velocidad_bici_kmh * 60 + kmMetro / velodicad_metro_kmh * 60);
        return String.format("Mas ecologico: Bicicleta 3 km + Metro %.1f km | %d min | $%.2f", kmMetro, minutos, 3550.0);
    }
}
