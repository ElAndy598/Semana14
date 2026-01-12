package proveedores.negocio;

public class Contrato {
    private double precio;
    private int duracionMeses;
    private boolean activo;

    public Contrato(double precio, int duracionMeses) {
        this.precio = precio;
        this.duracionMeses = duracionMeses;
        this.activo = true;
    }

    public double getPrecio() {
        return precio;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public boolean isActivo() {
        return activo;
    }

    @Override
    public String toString() {
        return "\n--------Contrato-------\n" + "\nPrecio: "
                + precio + "\nDuracion (en meses): "
                + duracionMeses + "\nEstado del contrato: " + activo;
    }
}
