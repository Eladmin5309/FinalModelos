package Facade;

public class ProgramadorRutas {
    private final String[] rutasDisponibles = {"Centro", "Occidente", "Sur"};
    private int siguienteRuta = 0;

    public String asignarRuta() {
        String ruta = rutasDisponibles[siguienteRuta % rutasDisponibles.length];
        siguienteRuta++;
        return ruta;
    }
}
