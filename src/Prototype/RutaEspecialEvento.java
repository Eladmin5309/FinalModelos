package Prototype;

import java.util.List;

public class RutaEspecialEvento extends ServicioRuta {
    private final double recargo;

    public RutaEspecialEvento(String codigo, String horario, List<String> paradas, double recargo) {
        super(codigo, horario, paradas);
        this.recargo = recargo;
    }

    @Override
    public ServicioRuta clonar() {
        return new RutaEspecialEvento(codigo, horario, paradas, recargo);
    }

    @Override
    public double calcularTarifa() {
        return 3200.0 + recargo;
    }
}
