package uam.finalB;

public class UnidadGeneracion {

    private String codigo;
    private String nombreUnidad;
    private double tarifaBase;

    public UnidadGeneracion(String codigo, String nombreUnidad, double tarifaBase) {
        this.codigo = codigo;
        this.nombreUnidad = nombreUnidad;
        this.tarifaBase = tarifaBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreUnidad() {
        return nombreUnidad;
    }

    public void setNombreUnidad(String nombreUnidad) {
        this.nombreUnidad = nombreUnidad;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double calcularTarifaEfectiva() {
        return tarifaBase;
    }
}