/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

public class UnidadTransporte {
    private final String placa;
    private String rutaAsignada;
    private EstadoVehiculo estadoActual;

    public UnidadTransporte(String placa) {
        this.placa = placa;
        this.rutaAsignada = "Ninguna";
        this.estadoActual = new EstadoDisponible();
    }

    public void cambiarEstado(EstadoVehiculo nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }

    public String asignarServicio(String ruta) {
        return estadoActual.asignarServicio(this, ruta);
    }

    public String iniciarRecorrido() {
        return estadoActual.iniciarRecorrido(this);
    }

    public String finalizarRecorrido() {
        return estadoActual.finalizarRecorrido(this);
    }

    public String enviarMantenimiento() {
        return estadoActual.enviarMantenimiento(this);
    }

    public String getPlaca() {
        return placa;
    }

    public String getRutaAsignada() {
        return rutaAsignada;
    }

    public void setRutaAsignada(String rutaAsignada) {
        this.rutaAsignada = rutaAsignada;
    }

    public String obtenerEstadoActual() {
        return estadoActual.obtenerNombreEstado();
    }
}