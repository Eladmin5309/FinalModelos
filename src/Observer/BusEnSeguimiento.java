package Observer;

public class BusEnSeguimiento extends Sujeto {
    private final String ruta;
    private int paradaActual;

    public BusEnSeguimiento(String ruta) {
        this.ruta = ruta;
        this.paradaActual = 0;
    }

    public void avanzarParada() {
        paradaActual++;
        notificar(ruta, paradaActual);   // cada avance avisa a todos los suscritos
    }
}
