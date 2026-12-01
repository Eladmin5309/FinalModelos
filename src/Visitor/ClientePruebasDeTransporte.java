package Visitor;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

/**
 * Pruebas del patron Visitor: cada metodo aplica un visitante
 * y compara el resultado obtenido con el esperado.
 */
public class ClientePruebasDeTransporte {

    private static final double TOLERANCIA = 0.001;

    private final Entrada entrada;
    private final Vista vista;

    private final Bus bus = new Bus("SXT-245", 30, 40);
    private final Taxi taxi = new Taxi("WMB-871", 12);
    private final Metro metro = new Metro("Linea_A", 200, 25);

    private int aprobadas;
    private int fallidas;

    public ClientePruebasDeTransporte() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== PRUEBAS DEL SISTEMA DE TRANSPORTE (VISITOR) ===");
        vista.mostrarMensaje("Seleccione prueba (1: Tarifa por vehiculo, 2: Recaudo de la flota, "
                + "3: Emisiones, 4: Reporte, 5: Todas):");
        String opcion = entrada.capturarDato();

        switch (opcion) {
            case "1":
                probarTarifaPorVehiculo();
                break;
            case "2":
                probarTarifaDeLaFlota();
                break;
            case "3":
                probarEmisionesDeLaFlota();
                break;
            case "4":
                probarReporteDeLaFlota();
                break;
            case "5":
                probarTarifaPorVehiculo();
                probarTarifaDeLaFlota();
                probarEmisionesDeLaFlota();
                probarReporteDeLaFlota();
                break;
            default:
                vista.mostrarMensaje("Opcion invalida.");
                return;
        }
        vista.mostrarMensaje(String.format("%nResultado: %d aprobadas, %d fallidas", aprobadas, fallidas));
    }

    /** Un visitante nuevo por vehiculo: cada uno se cobra distinto. */
    private void probarTarifaPorVehiculo() {
        vista.mostrarMensaje("\n1. Tarifa por tipo de vehiculo");
        verificarValor("Bus: 30 pasajeros x $2.950", 88_500, tarifaDe(bus));
        verificarValor("Taxi: $4.900 + 12 km x $1.200", 19_300, tarifaDe(taxi));
        verificarValor("Metro: 200 pasajeros x $3.550", 710_000, tarifaDe(metro));
    }

    /** El mismo visitante recorre toda la flota y acumula el total. */
    private void probarTarifaDeLaFlota() {
        vista.mostrarMensaje("\n2. Recaudo total de la flota");
        CalculadoraTarifas tarifas = new CalculadoraTarifas();
        crearFlota().aceptar(tarifas);
        verificarValor("Total recaudado", 817_800, tarifas.getTotalRecaudado());
    }

    /** Una operacion distinta sobre los mismos elementos, sin modificarlos. */
    private void probarEmisionesDeLaFlota() {
        vista.mostrarMensaje("\n3. Emisiones de la flota");
        CalculadoraEmisiones emisiones = new CalculadoraEmisiones();
        crearFlota().aceptar(emisiones);
        verificarValor("kg de CO2 (52 + 2,28 + 1)", 55.28, emisiones.getTotalKgCO2());
    }

    private void probarReporteDeLaFlota() {
        vista.mostrarMensaje("\n4. Reporte de la flota");
        GeneradorReporte generador = new GeneradorReporte();
        crearFlota().aceptar(generador);
        String reporte = generador.getReporte();
        for (String linea : reporte.split(System.lineSeparator())) {
            vista.mostrarMensaje("   " + linea);
        }
        verificar("El reporte tiene una linea por vehiculo", reporte.lines().count() == 3);
        verificar("El reporte incluye la placa del taxi", reporte.contains("WMB-871"));
    }

    // Utilidades de las pruebas

    private Flota crearFlota() {
        Flota flota = new Flota();
        flota.agregar(bus);
        flota.agregar(taxi);
        flota.agregar(metro);
        return flota;
    }

    private double tarifaDe(Element vehiculo) {
        CalculadoraTarifas tarifas = new CalculadoraTarifas();
        vehiculo.aceptar(tarifas);
        return tarifas.getTotalRecaudado();
    }

    private void verificarValor(String descripcion, double esperado, double obtenido) {
        String detalle = String.format("%s -> esperado %,.2f, obtenido %,.2f", descripcion, esperado, obtenido);
        verificar(detalle, Math.abs(esperado - obtenido) < TOLERANCIA);
    }

    private void verificar(String descripcion, boolean condicion) {
        if (condicion) {
            aprobadas++;
        } else {
            fallidas++;
        }
        vista.mostrarMensaje((condicion ? "   [OK]    " : "   [FALLO] ") + descripcion);
    }
}