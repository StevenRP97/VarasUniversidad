package uam.semana13B;

public class MotocicletaReparto extends VehiculoOperativo {
    private int cilindradaCC;

    public MotocicletaReparto(String codigo, String modelo, double costoBase, int cilindradaCC) {
        super(codigo, modelo, costoBase);
        this.cilindradaCC = cilindradaCC;
    }

    public int getCilindradaCC() {
        return cilindradaCC;
    }

    public void setCilindradaCC(int cilindradaCC) {
        this.cilindradaCC = cilindradaCC;
    }

    @Override
    public double calcularCostoOperativo() {
        return getCostoBase() + (cilindradaCC * 40.0);
    }
}