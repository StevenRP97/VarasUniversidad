package uam.semana13C;

public class Laptop extends ProductoTech {
    private int ramGB;

    public Laptop(String codigo, String descripcion, double precioBase, int ramGB) {
        super(codigo, descripcion, precioBase);
        this.ramGB = ramGB;
    }

    public int getRamGB() {
        return ramGB;
    }

    public void setRamGB(int ramGB) {
        this.ramGB = ramGB;
    }

    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() + (ramGB * 5000.0);
    }
}