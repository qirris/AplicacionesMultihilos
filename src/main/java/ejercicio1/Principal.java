package ejercicio1;

import java.util.Arrays;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        int aforo;

        // Usamos el nombre completo de la librería porque aquí también existe la clase Entrada.
        do {
            System.out.print("Introduce un aforo mayor que cero: ");
            aforo = org.iesalandalus.programacion.utilidades.Entrada.entero();
        } while (aforo <= 0);

        Concierto concierto = new Concierto(aforo);

        // Preparamos las tres colas. Todas las taquillas comparten el mismo concierto.
        Taquilla taquilla1 = new Taquilla("Taquilla 1", Arrays.asList(
                new Cliente("Ana", 3), new Cliente("Luis", 1)), concierto);

        Taquilla taquilla2 = new Taquilla("Taquilla 2", Arrays.asList(
                new Cliente("Marta", 2), new Cliente("Pablo", 1)), concierto);

        Taquilla taquilla3 = new Taquilla("Taquilla 3", Arrays.asList(
                new Cliente("Lucía", 3), new Cliente("Hugo", 1)), concierto);

        // Creamos los hilos extendiendo Thread, implementando Runnable y usando una lambda.
        Thread hilo1 = new TaquillaThread(taquilla1);
        Thread hilo2 = new Thread(new TaquillaRunnable(taquilla2), taquilla2.getNombre());
        Thread hilo3 = new Thread(() -> taquilla3.atenderCola(), taquilla3.getNombre());

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            // Esperamos a que terminen las tres taquillas antes de mostrar el informe.
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            hilo1.interrupt();
            hilo2.interrupt();
            hilo3.interrupt();
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido la espera de las taquillas.");
            return;
        }

        List<Entrada> entradas = concierto.getEntradasVendidas();
        System.out.println("\nInforme final de ventas");

        for (Entrada entrada : entradas) {
            System.out.printf("Entrada %d - %s - %s%n",
                    entrada.getNumero(), entrada.getComprador(), entrada.getTaquilla());
        }

        System.out.println("Total vendido: " + entradas.size());
        System.out.println("Localidades restantes: " + concierto.getLocalidadesRestantes());
    }
}