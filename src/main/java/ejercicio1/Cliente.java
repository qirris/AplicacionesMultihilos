package ejercicio1;

public class Cliente {

    private final String nombre;
    private final int numeroEntradas;

    public Cliente(String nombre, int numeroEntradas) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }

        if (numeroEntradas <= 0) {
            throw new IllegalArgumentException("El número de entradas debe ser mayor que cero.");
        }

        this.nombre = nombre.trim();
        this.numeroEntradas = numeroEntradas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroEntradas() {
        return numeroEntradas;
    }
}