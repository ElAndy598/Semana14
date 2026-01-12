package proveedores.negocio;

public class ProveedorPasarelasPago extends Proveedor{
    public ProveedorPasarelasPago(String nombreProveedor, String pais) {
        super(nombreProveedor, pais);
    }
    @Override
    public String getTipoProveedor() {
        return "ProveedorPasarelasPago";
    }
}
