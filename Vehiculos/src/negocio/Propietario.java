package negocio;

import java.util.List;

public class Propietario {
    private String cedula;
    private String nombre;
    private String telefono;

    public Propietario(String cedula, String nombre, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "\n-Cedula del propietario=" + cedula +
                "\n-Nombre del propietario= " + nombre +
                "\n-Telefono del propietario= " +  telefono;
    }
}
