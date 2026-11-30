package Facade;

// Punto unico para iniciar el turno: oculta el orden y las reglas de cada subsistema
public class InicioTurnoFacade {
    private final PruebaAlcoholemia alcoholemia;
    private final InspeccionVehiculo inspeccion;
    private final ProgramadorRutas programador;

    public InicioTurnoFacade() {
        this.alcoholemia = new PruebaAlcoholemia();
        this.inspeccion = new InspeccionVehiculo();
        this.programador = new ProgramadorRutas();
    }

    public String iniciarTurno(String conductor, String placa, double gradoAlcohol, int kmDesdeMantenimiento) {
        if (!alcoholemia.aprobar(gradoAlcohol)) {
            return "Turno RECHAZADO para " + conductor + ": no supero la prueba de alcoholemia.";
        }
        if (!inspeccion.aprobar(kmDesdeMantenimiento)) {
            return "Turno RECHAZADO: el vehiculo " + placa + " necesita mantenimiento.";
        }
        String ruta = programador.asignarRuta();
        return String.format("Turno APROBADO | Conductor: %s | Vehiculo: %s | Ruta asignada: %s",
                conductor, placa, ruta);
    }
}
