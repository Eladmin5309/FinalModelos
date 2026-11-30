package AbstractFactory;

// Crea productos que siempre pertenecen a la misma familia de energia
public interface FabricaFlota {
    Vehiculo crearVehiculo();
    PuntoAbastecimiento crearPuntoAbastecimiento();
}
