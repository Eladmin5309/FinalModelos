package Prototype;

import entrada.Entrada;
import entrada.EntradaConsola;
import java.util.List;
import salida.Vista;
import salida.VistaConsola;

public class ClientePrototype {
    private final Entrada entrada;
    private final Vista vista;

    public ClientePrototype() {
        this.entrada = new EntradaConsola();
        this.vista = new VistaConsola();
    }

    public void Ejecutar() {
        vista.mostrarMensaje("=== CREACION DE SERVICIOS A PARTIR DE PLANTILLAS (PROTOTYPE) ===");
        ServicioRuta plantillaTroncal = new RutaTroncal("B75", "05:00-23:00",
                List.of("Portal_Norte", "Calle_100", "Calle_72", "Av_Jimenez"));
        ServicioRuta plantillaEvento = new RutaEspecialEvento("EV1", "17:00-01:00",
                List.of("Portal_Norte", "Estadio"), 1500.0);

        vista.mostrarMensaje("Seleccione plantilla a copiar (1: Ruta troncal B75, 2: Ruta especial de evento):");
        ServicioRuta plantilla = entrada.capturarDato().equals("2") ? plantillaEvento : plantillaTroncal;

        // El nuevo servicio nace como copia y luego se ajusta, sin tocar la plantilla
        ServicioRuta nuevoServicio = plantilla.clonar();

        vista.mostrarMensaje("Ingrese codigo del nuevo servicio:");
        nuevoServicio.setCodigo(entrada.capturarDato());
        vista.mostrarMensaje("Ingrese horario del nuevo servicio (ej. 22:00-04:00):");
        nuevoServicio.setHorario(entrada.capturarDato());
        vista.mostrarMensaje("Ingrese parada adicional (sin espacios):");
        nuevoServicio.agregarParada(entrada.capturarDato());

        vista.mostrarMensaje("\n--- Plantilla Original (sin cambios) ---");
        vista.mostrarMensaje(plantilla.describir());
        vista.mostrarMensaje("--- Nuevo Servicio Clonado ---");
        vista.mostrarMensaje(nuevoServicio.describir());
        vista.mostrarMensaje("Revisión mismo objeto en memoria: " + (plantilla == nuevoServicio));
    }
}
