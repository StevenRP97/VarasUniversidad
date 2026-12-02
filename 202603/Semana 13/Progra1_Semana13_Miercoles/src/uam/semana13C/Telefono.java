package uam.semana13C;

public class Telefono extends ProductoTech {
    private int almacenamientoGB;

    public Telefono(String codigo, String descripcion, double precioBase, int almacenamientoGB) {
        super(codigo, descripcion, precioBase);
        this.almacenamientoGB = almacenamientoGB;
    }

    public int getAlmacenamientoGB() {
        return almacenamientoGB;
    }

    public void setAlmacenamientoGB(int almacenamientoGB) {
        this.almacenamientoGB = almacenamientoGB;
    }

    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() + (almacenamientoGB * 300.0);
    }
}