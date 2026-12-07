package ejercicio2;

public class Encargo {

    private final int identificador;
    private final int numeroFotografias;
    private final int precioPorFotografia;
    private final int duracionMilisegundos;

    public Encargo(int identificador, int numeroFotografias,
                   int precioPorFotografia, int duracionMilisegundos) {
        // Guardamos los datos recibidos. La tarea de impresión los validará.
        this.identificador = identificador;
        this.numeroFotografias = numeroFotografias;
        this.precioPorFotografia = precioPorFotografia;
        this.duracionMilisegundos = duracionMilisegundos;
    }

    public int getIdentificador() {
        return identificador;
    }

    public int getNumeroFotografias() {
        return numeroFotografias;
    }

    public int getPrecioPorFotografia() {
        return precioPorFotografia;
    }

    public int getDuracionMilisegundos() {
        return duracionMilisegundos;
    }
}