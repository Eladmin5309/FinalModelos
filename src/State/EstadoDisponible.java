/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public class EstadoDisponible implements EstadoVehiculo {

    @Override
    public String asignarServicio(UnidadTransporte contexto, String ruta) {
        contexto.setRutaAsignada(ruta);
        contexto.cambiarEstado(new EstadoAsignado());
        return "[EXITO] Servicio '" + ruta + "' asignado al vehiculo " + contexto.getPlaca() + ". Nuevo estado: ASIGNADO.";
    }

    @Override
    public String iniciarRecorrido(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] El vehiculo esta DISPONIBLE pero aun no tiene una ruta asignada.";
    }

    @Override
    public String finalizarRecorrido(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] No hay ningun recorrido activo para finalizar.";
    }

    @Override
    public String enviarMantenimiento(UnidadTransporte contexto) {
        contexto.cambiarEstado(new EstadoMantenimiento());
        return "[EXITO] Vehiculo " + contexto.getPlaca() + " enviado a taller. Nuevo estado: MANTENIMIENTO.";
    }

    @Override
    public String obtenerNombreEstado() {
        return "DISPONIBLE";
    }
}
