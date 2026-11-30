/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public interface EstadoVehiculo {
    String asignarServicio(UnidadTransporte contexto, String ruta);
    String iniciarRecorrido(UnidadTransporte contexto);
    String finalizarRecorrido(UnidadTransporte contexto);
    String enviarMantenimiento(UnidadTransporte contexto);
    String obtenerNombreEstado();
}
