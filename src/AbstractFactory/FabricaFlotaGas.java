package AbstractFactory;

public class FabricaFlotaGas implements FabricaFlota {
    @Override
    public Vehiculo crearVehiculo() {
        return new BusGas();
    }

    @Override
    public PuntoAbastecimiento crearPuntoAbastecimiento() {
        return new SurtidorGas();
    }
}
