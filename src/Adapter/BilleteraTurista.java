package Adapter;

// Billetera de un proveedor externo para turistas: solo maneja dolares y no se puede modificar
public class BilleteraTurista {
    private double saldoDolares;

    public BilleteraTurista(double saldoDolares) {
        this.saldoDolares = saldoDolares;
    }

    public boolean debitarDolares(double dolares) {
        if (dolares > saldoDolares) {
            return false;
        }
        saldoDolares -= dolares;
        return true;
    }

    public double getSaldoDolares() {
        return saldoDolares;
    }
}
