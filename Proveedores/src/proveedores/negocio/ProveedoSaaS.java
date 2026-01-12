package proveedores.negocio;

public class ProveedoSaaS extends Proveedor{
    public ProveedoSaaS(String nombreProveedor, String pais) {
        super(nombreProveedor, pais);
    }

    @Override
    public String getTipoProveedor() {
        return "ProveedorSaaS";
    }
}
