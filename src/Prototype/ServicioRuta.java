package Prototype;

import java.util.ArrayList;
import java.util.List;

public abstract class ServicioRuta {
    protected String codigo;
    protected String horario;
    protected final List<String> paradas;

    protected ServicioRuta(String codigo, String horario, List<String> paradas) {
        this.codigo = codigo;
        this.horario = horario;
        this.paradas = new ArrayList<>(paradas);   // cada servicio tiene su propia lista
    }

    public abstract ServicioRuta clonar();
    public abstract double calcularTarifa();

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void agregarParada(String parada) {
        paradas.add(parada);
    }

    public String describir() {
        return String.format("%s | Horario: %s | Paradas: %s | Tarifa: $%.2f",
                codigo, horario, paradas, calcularTarifa());
    }
}
