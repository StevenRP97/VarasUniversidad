package uam.semana13D;

public class CamionCarga extends VehiculoOperativo {
    private int capacidadToneladas;

    public CamionCarga(String codigo, String modelo, double costoBase, int capacidadToneladas) {
        super(codigo, modelo, costoBase);
        this.capacidadToneladas = capacidadToneladas;
    }

    public int getCapacidadToneladas() {
        return capacidadToneladas;
    }

    public void setCapacidadToneladas(int capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public double calcularCostoOperativo() {
        return getCostoBase() + (capacidadToneladas * 12000.0);
    }
}