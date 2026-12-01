package Composite;

import java.util.ArrayList;
import java.util.List;

public class EtapaViaje extends ParteViaje {
    private final List<ParteViaje> partes = new ArrayList<>();

    public EtapaViaje(String nombre) {
        super(nombre);
    }

    public void agregar(ParteViaje parte) {
        partes.add(parte);
    }

    @Override
    public int calcularMinutos() {
        int total = 0;
        for (ParteViaje parte : partes) {
            total += parte.calcularMinutos();   // cada parte responde igual, sea hoja o etapa
        }
        return total;
    }

    @Override
    public double calcularCosto() {
        double total = 0;
        for (ParteViaje parte : partes) {
            total += parte.calcularCosto();
        }
        return total;
    }

    @Override
    public List<String> detallar(String sangria) {
        List<String> lineas = new ArrayList<>();
        lineas.add(String.format("%s+ %s: %d min | $%.2f", sangria, nombre, calcularMinutos(), calcularCosto()));
        for (ParteViaje parte : partes) {
            lineas.addAll(parte.detallar(sangria + "    "));
        }
        return lineas;
    }
}
