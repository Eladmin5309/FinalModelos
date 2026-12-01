package Prototype;

import java.util.List;

public class RutaTroncal extends ServicioRuta {

    public RutaTroncal(String codigo, String horario, List<String> paradas) {
        super(codigo, horario, paradas);
    }

    @Override
    public ServicioRuta clonar() {
        return new RutaTroncal(codigo, horario, paradas);
    }

    @Override
    public double calcularTarifa() {
        return 3200.0;
    }
}
