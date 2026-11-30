package uam.semana13B;

public class VehiculoOperativo {
    private String codigo;
    private String modelo;
    private double costoBase;

    public VehiculoOperativo(String codigo, String modelo, double costoBase) {
        this.codigo = codigo;
        this.modelo = modelo;
        this.costoBase = costoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public double calcularCostoOperativo() {
        return costoBase;
    }
}