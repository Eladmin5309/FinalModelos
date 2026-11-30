/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public class EstadoAsignado implements EstadoVehiculo {

    @Override
    public String asignarServicio(UnidadTransporte contexto, String ruta) {
        return "[ACCION DENEGADA] El vehiculo ya tiene la ruta '" + contexto.getRutaAsignada() + "' asignada.";
    }

    @Override
    public String iniciarRecorrido(UnidadTransporte contexto) {
        contexto.cambiarEstado(new EstadoEnRuta());
        return "[EXITO] Vehiculo " + contexto.getPlaca() + " inicio trayecto en '" + contexto.getRutaAsignada() + "'. Nuevo estado: EN RUTA.";
    }

    @Override
    public String finalizarRecorrido(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] El vehiculo aun no ha iniciado el recorrido.";
    }

    @Override
    public String enviarMantenimiento(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] Debe completar o cancelar el servicio asignado antes de ingresar a taller.";
    }

    @Override
    public String obtenerNombreEstado() {
        return "ASIGNADO";
    }
}
