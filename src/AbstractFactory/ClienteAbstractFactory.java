package AbstractFactory;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteAbstractFactory {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteAbstractFactory() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== PLANEACION DE FLOTA POR TIPO DE ENERGIA (ABSTRACT FACTORY) ===");
        vista.mostrarMensaje("Seleccione tipo de flota (1: Electrica, 2: Gas natural):");
        String opcion = entrada.capturarDato();

        vista.mostrarMensaje("Ingrese kilometros que recorrera el bus en la jornada:");
        double km = Double.parseDouble(entrada.capturarDato());

        FabricaFlota fabrica = elegirFabrica(opcion);

        // El cliente solo conoce las interfaces: nunca mezcla un bus con un punto de otra familia
        Vehiculo bus = fabrica.crearVehiculo();
        PuntoAbastecimiento punto = fabrica.crearPuntoAbastecimiento();

        int recargas = Math.max(0, (int) Math.ceil(km / bus.autonomiaKm()) - 1);
        int minutosDetenido = recargas * punto.minutosPorRecarga();

        vista.mostrarMensaje("\n--- Plan de la Jornada ---");
        vista.mostrarMensaje(String.format("Vehiculo: %s | Autonomia: %.0f km", bus.describir(), bus.autonomiaKm()));
        vista.mostrarMensaje(String.format("Abastecimiento: %s | %d min por recarga", punto.describir(), punto.minutosPorRecarga()));
        vista.mostrarMensaje(String.format("Recargas durante la jornada: %d | Tiempo detenido: %d min", recargas, minutosDetenido));
    }

    private FabricaFlota elegirFabrica(String opcion) {
        switch (opcion) {
            case "1":
                return new FabricaFlotaElectrica();
            case "2":
                return new FabricaFlotaGas();
            default:
                vista.mostrarMensaje("Opcion invalida. Se usara la flota electrica por defecto.");
                return new FabricaFlotaElectrica();
        }
    }
}
