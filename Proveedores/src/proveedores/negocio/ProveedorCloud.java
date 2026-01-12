package proveedores.negocio;

public class ProveedorCloud extends Proveedor{

    public ProveedorCloud(String nombreProveedor, String pais) {
        super(nombreProveedor, pais);
    }

    @Override
    public String getTipoProveedor() {
        return "ProveedorCloud";
    }
}
