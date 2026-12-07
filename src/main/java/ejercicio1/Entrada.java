package ejercicio1;

public class Entrada {

    private final int numero;
    private final String comprador;
    private final String taquilla;

    public Entrada(int numero, String comprador, String taquilla) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de entrada debe ser positivo.");
        }

        if (comprador == null || comprador.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del comprador es obligatorio.");
        }

        if (taquilla == null || taquilla.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la taquilla es obligatorio.");
        }

        this.numero = numero;
        this.comprador = comprador.trim();
        this.taquilla = taquilla.trim();
    }

    public int getNumero() {
        return numero;
    }

    public String getComprador() {
        return comprador;
    }

    public String getTaquilla() {
        return taquilla;
    }
}