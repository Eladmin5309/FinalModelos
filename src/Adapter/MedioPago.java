package Adapter;

// Interfaz que ya usan los validadores de pasaje del sistema
public interface MedioPago {
    boolean pagarPasaje(double valorPesos);
    String consultarSaldo();
}
