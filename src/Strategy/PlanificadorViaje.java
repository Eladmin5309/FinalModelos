package Strategy;

public class PlanificadorViaje {
    private EstrategiaViaje estrategia;

    public PlanificadorViaje(EstrategiaViaje estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaViaje estrategia) {
        this.estrategia = estrategia;   // se puede cambiar en cualquier momento
    }

    public String planificar(double distanciaKm) {
        return estrategia.planificar(distanciaKm);
    }
}
