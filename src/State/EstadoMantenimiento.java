/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public class EstadoMantenimiento implements EstadoVehiculo {

    @Override
    public String asignarServicio(UnidadTransporte contexto, String ruta) {
        return "[ACCION DENEGADA] Vehiculo fuera de servicio por MANTENIMIENTO.";
    }

    @Override
    public String iniciarRecorrido(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] Vehiculo en taller; no puede iniciar recorridos.";
    }

    @Override
    public String finalizarRecorrido(UnidadTransporte contexto) {
        contexto.cambiarEstado(new EstadoDisponible());
        return "[EXITO] Revision tecnica completada. Vehiculo " + contexto.getPlaca() + " habilitado nuevamente como DISPONIBLE.";
    }

    @Override
    public String enviarMantenimiento(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] El vehiculo ya se encuentra en el taller de mantenimiento.";
    }

    @Override
    public String obtenerNombreEstado() {
        return "MANTENIMIENTO";
    }
}
