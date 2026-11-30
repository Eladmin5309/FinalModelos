package Composite;

import java.util.List;

public class Trayecto extends ParteViaje {
    private final String medio;
    private final int minutos;
    private final double costo;

    public Trayecto(String nombre, String medio, int minutos, double costo) {
        super(nombre);
        this.medio = medio;
        this.minutos = minutos;
        this.costo = costo;
    }

    @Override
    public int calcularMinutos() {
        return minutos;
    }

    @Override
    public double calcularCosto() {
        return costo;
    }

    @Override
    public List<String> detallar(String sangria) {
        return List.of(String.format("%s- %s (%s): %d min | $%.2f", sangria, nombre, medio, minutos, costo));
    }
}
