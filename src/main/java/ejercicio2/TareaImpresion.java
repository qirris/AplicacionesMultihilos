package ejercicio2;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TareaImpresion implements Callable<Justificante> {

    private final Encargo encargo;
    private final AtomicInteger impresionesCorrectas;

    public TareaImpresion(Encargo encargo, AtomicInteger impresionesCorrectas) {
        this.encargo = encargo;
        this.impresionesCorrectas = impresionesCorrectas;
    }

    @Override
    public Justificante call() throws InterruptedException {
        // Validamos el encargo dentro del hilo que lo imprime.
        if (encargo == null || encargo.getIdentificador() <= 0) {
            throw new IllegalArgumentException("El identificador del encargo no es válido.");
        }
        if (encargo.getNumeroFotografias() <= 0) {
            throw new IllegalArgumentException("El número de fotografías debe ser positivo.");
        }
        if (encargo.getPrecioPorFotografia() <= 0) {
            throw new IllegalArgumentException("El precio por fotografía debe ser positivo.");
        }
        if (encargo.getDuracionMilisegundos() != 500) {
            throw new IllegalArgumentException("La duración de la impresión debe ser de 500 ms.");
        }

        Thread.sleep(encargo.getDuracionMilisegundos());

        long importe = (long) encargo.getNumeroFotografias() * encargo.getPrecioPorFotografia();
        Justificante justificante = new Justificante(
                encargo.getIdentificador(), importe, Thread.currentThread().getName());

        // Sumamos una impresión solo después de completarla correctamente.
        impresionesCorrectas.incrementAndGet();
        return justificante;
    }
}