package abstractas.utilitayo;

import abstractas.negocio.*;

import java.util.ArrayList;
import java.util.List;

public class Utili {
    private List<Empleado> empleados;

    public Utili(List<Empleado> empleados) {
        this.empleados = new ArrayList<>();
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleado(String cedula, String nombre) throws Exception {
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            empleados.add(new Empleado(cedula, nombre));
        } else {
            throw new Exception("El número de cédula ingresado ya se encuentra registrado en el sistema");
        }
    }

    public int buscarEmpleado(String cedula) {
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getCedula().equals(cedula)) {
                return i;
            }
        }
        return -1;
    }

    public String listarEmpleados() throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        StringBuilder sb = new StringBuilder();
        for (Empleado a : empleados) {
            sb.append(a);
            sb.append("\n-------\n");
        }
        return sb.toString();
    }

    public void agregarMetodoAutenticacionHuella(String cedula, String huella, int nivelSeguridad) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        if (empleados.get(indice).cantidadRegistroHuella() == 0) {
            empleados.get(indice).adicionarAutenticacion(new HuellaDigital(nivelSeguridad, huella));
        } else {
            throw new Exception("El empleado con cédula " + cedula + " ya cuenta con una huella registrada");
        }
    }

    public void agregarMetodoAutenticacionRostro(String cedula, String patronRostro, int nivelSeguridad) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        if (empleados.get(indice).cantidadRegistroRostro() == 0) {
            empleados.get(indice).adicionarAutenticacion(new ReconocimientoFacial(nivelSeguridad, patronRostro));
        } else {
            throw new Exception("El empleado con cédula " + cedula + " ya cuenta con un patrón de rostro registrado");
        }
    }

    public void agregarMetodoAutenticacionToken(String cedula, String token, int nivelSeguridad) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        if (empleados.get(indice).cantidadRegistroToken() == 0) {
            empleados.get(indice).adicionarAutenticacion(new TokenSeguridad(nivelSeguridad, token));
        } else {
            throw new Exception("El empleado con cédula " + cedula + " ya cuenta con un token registrado");
        }
    }

    public int cantidadAutenticacionHuella(String cedula) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }
        return empleados.get(indice).cantidadRegistroHuella();
    }

    public int cantidadAutenticacionRostro(String cedula) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }
        return empleados.get(indice).cantidadRegistroRostro();
    }

    public int cantidadAutenticacionToken(String cedula) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }
        return empleados.get(indice).cantidadRegistroToken();
    }

    public int cantidadMetodosMayorUmbral(String cedula, int umbral) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }

        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        Empleado e = empleados.get(indice);
        if (e.getAutenticaciones().isEmpty()) {
            throw new Exception("El empleado no tiene métodos de autenticación registrados");
        }

        int contador = 0;
        for (MetodoAutenticacion m : e.getAutenticaciones()) {
            if (m.getNivelSeguridad() > umbral) {
                contador++;
            }
        }
        return contador;
    }

    public boolean autenticar(String cedula, String dato) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen registros por el momento");
        }

        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        Empleado e = empleados.get(indice);
        if (e.getAutenticaciones().isEmpty()) {
            throw new Exception("El empleado no tiene métodos de autenticación registrados");
        }

        for (MetodoAutenticacion m : e.getAutenticaciones()) {
            if (m.autenticar(dato)) {
                return true;
            }
        }
        return false;
    }

    public Empleado validarEmpleadoPorCedula(String cedula) throws Exception {
        if (empleados.isEmpty()) {
            throw new Exception("No existen empleados registrados");
        }

        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            throw new Exception("La cédula ingresada no pertenece a ningún empleado");
        }

        return empleados.get(indice);
    }
}
