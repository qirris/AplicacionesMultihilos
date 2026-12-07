package ejercicio2;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {

    private static final int NUMERO_ENCARGOS = 6;
    private static final int DURACION_IMPRESION = 500;
    private static final int INTERVALO_PROGRESO = 250;
    private static final int LIMITE_ESPERA = 500;

    public static void main(String[] args) {
        List<Encargo> encargos = leerEncargos();
        List<Future<Justificante>> futuros = new ArrayList<>();
        AtomicInteger impresionesCorrectas = new AtomicInteger(0);

        ExecutorService impresoras = Executors.newFixedThreadPool(3);
        ScheduledExecutorService seguimiento = Executors.newScheduledThreadPool(1);
        CountDownLatch informeTerminado = new CountDownLatch(1);

        try {
            // Guardamos los Future en el mismo orden en que enviamos los encargos.
            for (Encargo encargo : encargos) {
                futuros.add(impresoras.submit(new TareaImpresion(encargo, impresionesCorrectas)));
            }
            impresoras.shutdown();

            System.out.println("\nInforme de impresión");
            seguimiento.scheduleAtFixedRate(new Runnable() {

                private final List<Encargo> pendientes = new ArrayList<>();
                private int siguiente;
                private int intervalosEsperados;
                private boolean informeMostrado;

                @Override
                public void run() {
                    if (informeMostrado) {
                        return;
                    }

                    System.out.printf("Progreso: %d de %d impresiones correctas.%n",
                            impresionesCorrectas.get(), encargos.size());

                    try {
                        while (siguiente < futuros.size()) {
                            Encargo encargo = encargos.get(siguiente);
                            Future<Justificante> futuro = futuros.get(siguiente);

                            try {
                                // Consultamos el resultado sin detener los avisos de progreso.
                                mostrarJustificante(futuro.get(0, TimeUnit.MILLISECONDS));
                            } catch (TimeoutException e) {
                                // La espera se reparte entre avisos de 250 ms.
                                if (intervalosEsperados * INTERVALO_PROGRESO < LIMITE_ESPERA) {
                                    intervalosEsperados++;
                                    return;
                                }

                                pendientes.add(encargo);
                            } catch (ExecutionException e) {
                                System.out.printf("Encargo %d fallido - %s%n",
                                        encargo.getIdentificador(), e.getCause());
                            }

                            // Pasamos al siguiente encargo con su propio plazo de espera.
                            siguiente++;
                            intervalosEsperados = 0;
                        }

                        if (impresoras.isTerminated()) {
                            for (Encargo encargo : pendientes) {
                                System.out.printf("Encargo %d pendiente al vencer el plazo.%n",
                                        encargo.getIdentificador());
                            }

                            informeMostrado = true;
                            informeTerminado.countDown();
                        }
                    } catch (InterruptedException e) {
                        informeMostrado = true;
                        Thread.currentThread().interrupt();
                        System.err.println("Se ha interrumpido la revisión de los encargos.");
                        informeTerminado.countDown();
                    }
                }
            }, INTERVALO_PROGRESO, INTERVALO_PROGRESO, TimeUnit.MILLISECONDS);

            // Mantenemos el seguimiento activo hasta que termine el informe.
            informeTerminado.await();
        } catch (InterruptedException e) {
            impresoras.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido la espera del informe.");
        } finally {
            seguimiento.shutdownNow();
            impresoras.shutdown();
        }
    }

    private static List<Encargo> leerEncargos() {
        List<Encargo> encargos = new ArrayList<>();

        for (int i = 1; i <= NUMERO_ENCARGOS; i++) {
            System.out.print("Encargo " + i + " - número de fotografías: ");
            int fotografias = Entrada.entero();
            System.out.print("Encargo " + i + " - precio por fotografía en céntimos: ");
            int precio = Entrada.entero();

            encargos.add(new Encargo(i, fotografias, precio, DURACION_IMPRESION));
        }

        return encargos;
    }

    private static void mostrarJustificante(Justificante justificante) {
        System.out.printf("Encargo %d completado - %d céntimos - hilo %s.%n",
                justificante.getIdentificadorEncargo(),
                justificante.getImporteTotal(), justificante.getNombreHilo());
    }
}