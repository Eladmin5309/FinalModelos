/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

import entrada.Entrada;
import entrada.EntradaConsola;
import salida.Vista;
import salida.VistaConsola;

public class ClienteState {
    private final Entrada entrada;
    private final Vista vista;

    public ClienteState() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CICLO DE VIDA OPERATIVO DE VEHICULO (STATE) ===");
        vista.mostrarMensaje("Ingrese la placa del vehiculo a monitorear (ej. TUV890):");
        String placa = entrada.capturarDato();

        UnidadTransporte vehiculo = new UnidadTransporte(placa);
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMensaje("\n--------------------------------------------------");
            vista.mostrarMensaje("Vehiculo: " + vehiculo.getPlaca()
                    + " | Estado Actual: [" + vehiculo.obtenerEstadoActual() + "]"
                    + " | Ruta: " + vehiculo.getRutaAsignada());
            vista.mostrarMensaje("Seleccione evento operativo:");
            vista.mostrarMensaje("1: Asignar servicio/ruta");
            vista.mostrarMensaje("2: Iniciar recorrido");
            vista.mostrarMensaje("3: Finalizar recorrido / Liberar de taller");
            vista.mostrarMensaje("4: Enviar a mantenimiento");
            vista.mostrarMensaje("5: Salir");

            String opcion = entrada.capturarDatoRango(1, 5);
            if ("ERROR".equals(opcion)) {
                vista.mostrarMensaje("Entrada invalida. Cerrando consola de operaciones.");
                break;
            }

            switch (opcion) {
                case "1":
                    vista.mostrarMensaje("Ingrese nombre o codigo de la ruta (sin espacios):");
                    String ruta = entrada.capturarDato();
                    vista.mostrarMensaje(vehiculo.asignarServicio(ruta));
                    break;
                case "2":
                    vista.mostrarMensaje(vehiculo.iniciarRecorrido());
                    break;
                case "3":
                    vista.mostrarMensaje(vehiculo.finalizarRecorrido());
                    break;
                case "4":
                    vista.mostrarMensaje(vehiculo.enviarMantenimiento());
                    break;
                case "5":
                    continuar = false;
                    vista.mostrarMensaje("Finalizando monitoreo de estado.");
                    break;
            }
        }
    }
}