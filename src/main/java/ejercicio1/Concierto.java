package ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Concierto {

    private final int aforoInicial;
    private final List<Entrada> entradasVendidas;

    public Concierto(int aforoInicial) {
        if (aforoInicial <= 0) {
            throw new IllegalArgumentException("El aforo inicial debe ser mayor que cero.");
        }

        this.aforoInicial = aforoInicial;
        entradasVendidas = new ArrayList<>();
    }

    public int getAforoInicial() {
        return aforoInicial;
    }

    public synchronized int getLocalidadesRestantes() {
        return aforoInicial - entradasVendidas.size();
    }

    public synchronized List<Entrada> getEntradasVendidas() {
        // Devolvemos una copia para proteger el listado del concierto.
        return new ArrayList<>(entradasVendidas);
    }

    public synchronized List<Entrada> venderEntradas(Cliente cliente, String taquilla) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio.");
        }

        if (taquilla == null || taquilla.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la taquilla es obligatorio.");
        }

        // Comprobamos y registramos la venta dentro del mismo método sincronizado.
        int solicitadas = cliente.getNumeroEntradas();
        int disponibles = aforoInicial - entradasVendidas.size();

        if (solicitadas > disponibles) {
            return new ArrayList<>();
        }

        List<Entrada> venta = new ArrayList<>();
        int primerNumero = entradasVendidas.size() + 1;

        for (int i = 0; i < solicitadas; i++) {
            venta.add(new Entrada(primerNumero + i, cliente.getNombre(), taquilla));
        }

        entradasVendidas.addAll(venta);
        return venta;
    }
}