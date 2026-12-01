package AbstractFactory;

public class FabricaFlotaElectrica implements FabricaFlota {
    @Override
    public Vehiculo crearVehiculo() {
        return new BusElectrico();
    }

    @Override
    public PuntoAbastecimiento crearPuntoAbastecimiento() {
        return new CargadorElectrico();
    }
}
