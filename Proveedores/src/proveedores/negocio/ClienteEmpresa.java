package proveedores.negocio;

import java.util.ArrayList;
import java.util.List;

public class ClienteEmpresa {
    private String nombreCliente;
    private List<Proveedor> proveedoresContratados;

    public ClienteEmpresa() {
        this.nombreCliente = "";
        this.proveedoresContratados = new ArrayList<>();
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void contratarProveedor(Proveedor p) throws  Exception{
        if (p != null && !proveedoresContratados.contains(p)) {
            proveedoresContratados.add(p);
        }
        if (proveedoresContratados.contains(p)){
            throw new Exception ("El proveedor ya ha sido ingresado");
        }
    }

    public void crearContratoProveedor(String nombreProveedor, double precio, int meses) throws Exception {
        if (precio <= 0){
            throw new Exception("Precio invalido, el valor debe ser mayor a cero");
        }
        if(meses<= 0){
            throw new Exception("El mes debe ser positivo");
        }
        Proveedor encontrado = null;
        for (Proveedor p : proveedoresContratados) {
            if (p.getNombreProveedor().equalsIgnoreCase(nombreProveedor)) {
                encontrado = p;
                break;
            }
        }

        if (encontrado == null) {
            throw new Exception("El cliente no tiene contratado ese proveedor");
        }
        Contrato c = new Contrato(precio, meses);
        encontrado.agregarContrato(c);
    }

    public boolean verificarTipoProveedor(String nombreProveedor) {
        for (Proveedor p : proveedoresContratados) {
            if (p.getTipoProveedor().equalsIgnoreCase(nombreProveedor)) {
                return true;
            }
        }
        return false;
    }

    public String listarContratosActivos() throws Exception {
        if (proveedoresContratados.isEmpty()) {
            throw new Exception("El cliente no tiene proveedores contratados por el momento");
        }

        StringBuilder sb = new StringBuilder();

        for (Proveedor p : proveedoresContratados) {
            for (Contrato c : p.getContratos()) {
                if (c.isActivo()) {
                    sb.append("-Cliente: ").append(nombreCliente).append("\n");
                    sb.append("-Proveedor: ").append(p.getNombreProveedor()).append("\n");
                    sb.append("-Tipo: ").append(p.getTipoProveedor()).append("\n");
                    sb.append("-Contrato\n");
                    sb.append("-Precio: ").append(c.getPrecio()).append("\n");
                    sb.append("-Duración: ").append(c.getDuracionMeses()).append(" meses\n");
                    sb.append("---------------------\n");
                }
            }
        }

        if (sb.length() == 0) {
            throw new Exception("No hay contratos activos para este cliente");
        }

        return sb.toString();
    }

}
