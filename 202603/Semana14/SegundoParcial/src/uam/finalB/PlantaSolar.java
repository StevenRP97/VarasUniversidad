package uam.finalB;

public class PlantaSolar extends UnidadGeneracion {

    private int panelesActivos;

    public PlantaSolar(String codigo, String nombreUnidad, double tarifaBase, int panelesActivos) {
        super(codigo, nombreUnidad, tarifaBase);
        this.panelesActivos = panelesActivos;
    }

    public int getPanelesActivos() {
        return panelesActivos;
    }

    public void setPanelesActivos(int panelesActivos) {
        this.panelesActivos = panelesActivos;
    }

    @Override
    public double calcularTarifaEfectiva() {
        return getTarifaBase() + (panelesActivos * 150.0);
    }
}