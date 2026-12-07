package ejercicio1;

public class TaquillaThread extends Thread {

    private final Taquilla taquilla;

    public TaquillaThread(Taquilla taquilla) {
        super(taquilla.getNombre());
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}