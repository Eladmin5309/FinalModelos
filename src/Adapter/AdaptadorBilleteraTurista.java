package Adapter;

public class AdaptadorBilleteraTurista implements MedioPago {
    private static final double PESOS_POR_DOLAR = 4000.0;
    private final BilleteraTurista billetera;

    public AdaptadorBilleteraTurista(BilleteraTurista billetera) {
        this.billetera = billetera;
    }

    @Override
    public boolean pagarPasaje(double valorPesos) {
        // Traduce la peticion en pesos a la operacion en dolares de la billetera
        double dolares = valorPesos / PESOS_POR_DOLAR;
        return billetera.debitarDolares(dolares);
    }

    @Override
    public String consultarSaldo() {
        double saldoPesos = billetera.getSaldoDolares() * PESOS_POR_DOLAR;
        return String.format("$%.2f COP (USD %.2f)", saldoPesos, billetera.getSaldoDolares());
    }
}
