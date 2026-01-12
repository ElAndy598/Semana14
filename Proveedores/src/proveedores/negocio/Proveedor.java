package proveedores.negocio;

import java.util.ArrayList;
import java.util.List;

public abstract class Proveedor {
    private String nombreProveedor;
    private String pais;
    private List<Contrato> contratos;

    public Proveedor(String nombreProveedor, String pais) {
        this.nombreProveedor = nombreProveedor;
        this.pais = pais;
        this.contratos = new ArrayList<>();
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public String getPais() {
        return pais;
    }


    public List<Contrato> getContratos() {
        return contratos;
    }

    public void agregarContrato(Contrato c){
            contratos.add(c);
    }
    public abstract String getTipoProveedor();

    @Override
    public String toString() {
        return "\nNombre del Proveedor: " + nombreProveedor +
                "\nPais: " + pais + "\nTipo de prooveedor: " + getTipoProveedor();
    }
}
