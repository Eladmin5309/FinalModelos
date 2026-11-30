package Facade;

public class InspeccionVehiculo {
    private static final int KM_MAXIMO_SIN_MANTENIMIENTO = 10000;

    public boolean aprobar(int kmDesdeMantenimiento) {
        return kmDesdeMantenimiento <= KM_MAXIMO_SIN_MANTENIMIENTO;
    }
}
