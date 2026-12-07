package uam.semana14B;

public class LoteInventario {
    private String bodega;
    private int cantidad;

    public LoteInventario() {
    }

    public LoteInventario(String bodega, int cantidad) {
        this.bodega = bodega;
        this.cantidad = cantidad;
    }

    public String getBodega() {
        return bodega;
    }

    public void setBodega(String bodega) {
        this.bodega = bodega;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "LoteInventario{" + "bodega=" + bodega + ", cantidad=" + cantidad + '}';
    }
}