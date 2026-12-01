package Command;

public interface Orden {
    void ejecutar();
    void deshacer();
    String descripcion();
}
