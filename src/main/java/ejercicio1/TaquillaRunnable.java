package ejercicio1;

public class TaquillaRunnable implements Runnable {

    private final Taquilla taquilla;

    public TaquillaRunnable(Taquilla taquilla) {
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}