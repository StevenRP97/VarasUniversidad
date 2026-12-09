package uam.finalB;

public class TurbinaEolica extends UnidadGeneracion {

    private double velocidadVientoKmh;

    public TurbinaEolica(String codigo, String nombreUnidad, double tarifaBase, double velocidadVientoKmh) {
        super(codigo, nombreUnidad, tarifaBase);
        this.velocidadVientoKmh = velocidadVientoKmh;
    }

    public double getVelocidadVientoKmh() {
        return velocidadVientoKmh;
    }

    public void setVelocidadVientoKmh(double velocidadVientoKmh) {
        this.velocidadVientoKmh = velocidadVientoKmh;
    }

    @Override
    public double calcularTarifaEfectiva() {
        return getTarifaBase() + (velocidadVientoKmh * 800.0);
    }
}