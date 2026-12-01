package Facade;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteFacade {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteFacade() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== INICIO DE TURNO DEL CONDUCTOR (FACADE) ===");
        vista.mostrarMensaje("Ingrese nombre del conductor (sin espacios):");
        String conductor = entrada.capturarDato();

        vista.mostrarMensaje("Ingrese placa del vehiculo:");
        String placa = entrada.capturarDato();

        vista.mostrarMensaje("Ingrese resultado del alcoholimetro (grados):");
        double gradoAlcohol = Double.parseDouble(entrada.capturarDato());

        vista.mostrarMensaje("Ingrese kilometros recorridos desde el ultimo mantenimiento:");
        int km = Integer.parseInt(entrada.capturarDato());

        // Una sola llamada reemplaza tres revisiones distintas
        InicioTurnoFacade centro = new InicioTurnoFacade();
        vista.mostrarMensaje("\n--- Resultado del Inicio de Turno ---");
        vista.mostrarMensaje(centro.iniciarTurno(conductor, placa, gradoAlcohol, km));
    }
}
