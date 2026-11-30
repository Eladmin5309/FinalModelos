/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public class EstadoEnRuta implements EstadoVehiculo {

    @Override
    public String asignarServicio(UnidadTransporte contexto, String ruta) {
        return "[ACCION DENEGADA] El vehiculo se encuentra EN RUTA cubriendo '" + contexto.getRutaAsignada() + "'.";
    }

    @Override
    public String iniciarRecorrido(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] El recorrido ya se encuentra en curso.";
    }

    @Override
    public String finalizarRecorrido(UnidadTransporte contexto) {
        String rutaCompletada = contexto.getRutaAsignada();
        contexto.setRutaAsignada("Ninguna");
        contexto.cambiarEstado(new EstadoDisponible());
        return "[EXITO] Recorrido '" + rutaCompletada + "' finalizado con exito. Vehiculo " + contexto.getPlaca() + " vuelve a DISPONIBLE.";
    }

    @Override
    public String enviarMantenimiento(UnidadTransporte contexto) {
        return "[ACCION DENEGADA] No es posible enviar a mantenimiento un vehiculo en pleno servicio activo.";
    }

    @Override
    public String obtenerNombreEstado() {
        return "EN RUTA";
    }
}
