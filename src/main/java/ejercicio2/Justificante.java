package ejercicio2;

public class Justificante {

    private final int identificadorEncargo;
    private final long importeTotal;
    private final String nombreHilo;

    public Justificante(int identificadorEncargo, long importeTotal, String nombreHilo) {
        this.identificadorEncargo = identificadorEncargo;
        this.importeTotal = importeTotal;
        this.nombreHilo = nombreHilo;
    }

    public int getIdentificadorEncargo() {
        return identificadorEncargo;
    }

    public long getImporteTotal() {
        return importeTotal;
    }

    public String getNombreHilo() {
        return nombreHilo;
    }
}