package Command;

import java.util.ArrayDeque;
import java.util.Deque;

// Envia ordenes sin saber que hacen y guarda el historial para deshacer
public class ConsolaDespacho {
    private final Deque<Orden> historial = new ArrayDeque<>();

    public String enviar(Orden orden) {
        orden.ejecutar();
        historial.push(orden);
        return "Orden enviada: " + orden.descripcion();
    }

    public String deshacerUltima() {
        if (historial.isEmpty()) {
            return "No hay ordenes para deshacer.";
        }
        Orden ultima = historial.pop();
        ultima.deshacer();
        return "Orden deshecha: " + ultima.descripcion();
    }
}
