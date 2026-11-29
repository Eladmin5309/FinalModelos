package finalmodelos.visitor;

/**
 * Visitante concreto: calcula el dinero recaudado por cada vehículo.
 * Valores en pesos colombianos (de ejemplo).
 */
public class CalculadoraTarifas implements Visitor {

    private static final double tarifa_bus = 2_950;
    private static final double banderazo_taxi = 4_900;
    private static final double valorkm_taxi = 1_200;
    private static final double tarifa_metro = 3_550;

    private double totalRecaudado;

    @Override
    public void visitar(Bus bus) {
        totalRecaudado += bus.getPasajeros() * tarifa_bus;
    }

    @Override
    public void visitar(Taxi taxi) {
        totalRecaudado += banderazo_taxi + taxi.getKilometros() * valorkm_taxi;
    }

    @Override
    public void visitar(Metro metro) {
        totalRecaudado += metro.getPasajeros() * tarifa_metro;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }
}
	
	