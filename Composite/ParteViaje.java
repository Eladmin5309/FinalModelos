package Composite;

import java.util.List;

// Parte de un viaje: puede ser un trayecto simple o una etapa con varios trayectos
public abstract class ParteViaje {
    protected final String nombre;

    protected ParteViaje(String nombre) {
        this.nombre = nombre;
    }

    public abstract int calcularMinutos();
    public abstract double calcularCosto();
    public abstract List<String> detallar(String sangria);
}
