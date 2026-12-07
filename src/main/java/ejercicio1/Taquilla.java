package ejercicio1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Taquilla {

    private final String nombre;
    private final Queue<Cliente> colaClientes;
    private final Concierto concierto;

    public Taquilla(String nombre, List<Cliente> clientes, Concierto concierto) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la taquilla es obligatorio.");
        }

        if (clientes == null) {
            throw new IllegalArgumentException("La cola de clientes debe ser válida.");
        }

        if (concierto == null) {
            throw new IllegalArgumentException("El concierto es obligatorio.");
        }

        this.nombre = nombre.trim();
        this.colaClientes = new LinkedList<>();

        for (Cliente cliente : clientes) {
            if (cliente == null) {
                throw new IllegalArgumentException("La cola contiene un cliente nulo.");
            }
            colaClientes.add(cliente);
        }

        this.concierto = concierto;
    }

    public String getNombre() {
        return nombre;
    }

    public void atenderCola() {
        String hilo = Thread.currentThread().getName();

        while (!colaClientes.isEmpty()) {
            // Atendemos al primer cliente de esta cola.
            Cliente cliente = colaClientes.poll();
            System.out.printf("[%s] Cliente: %s - entradas solicitadas: %d.%n",
                    hilo, cliente.getNombre(), cliente.getNumeroEntradas());

            try {
                // Simulamos la atención antes de solicitar la venta.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Se ha interrumpido la atención en " + nombre + ".");
                return;
            }

            List<Entrada> venta = concierto.venderEntradas(cliente, nombre);

            if (venta.isEmpty()) {
                System.out.printf("[%s] Venta rechazada a %s por falta de localidades.%n",
                        hilo, cliente.getNombre());
            } else {
                List<Integer> numeros = new ArrayList<>();

                for (Entrada entrada : venta) {
                    numeros.add(entrada.getNumero());
                }

                System.out.printf("[%s] Entradas de %s: %s.%n",
                        hilo, cliente.getNombre(), numeros);
            }
        }
    }
}