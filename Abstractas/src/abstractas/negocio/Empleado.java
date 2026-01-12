package abstractas.negocio;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String cedula;
    private String nombre;
    List<MetodoAutenticacion> autenticaciones;

    public Empleado(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
        autenticaciones = new ArrayList<>();
    }


    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public List<MetodoAutenticacion> getAutenticaciones() {
        return autenticaciones;
    }

    public void adicionarAutenticacion(MetodoAutenticacion me) {
        autenticaciones.add(me);

    }

    public int cantidadRegistroHuella(){
        int cont = 0;
        for(MetodoAutenticacion me : autenticaciones){
            if(me instanceof HuellaDigital)
                cont ++;
        }
        return cont;
    }

    public int cantidadRegistroRostro(){
        int cont = 0;
        for(MetodoAutenticacion me : autenticaciones){
            if(me instanceof ReconocimientoFacial)
                cont ++;
        }
        return cont;
    }

    public int cantidadRegistroToken(){
        int cont = 0;
        for(MetodoAutenticacion me : autenticaciones){
            if(me instanceof TokenSeguridad)
                cont ++;
        }
        return cont;
    }

    public boolean autenticar(String dato, String tipo){
        for(MetodoAutenticacion me : autenticaciones){
            if(me.getTipo().equalsIgnoreCase(tipo))
                if(me.autenticar(dato))
                    return true;
        }
        return false;
    }

    public String autenticacionSeguridaMayorUmbral(int valor){
        String seguridad = "";
        for(MetodoAutenticacion me : autenticaciones){
            if(me.getNivelSeguridad() >= valor) {
                seguridad += me.getTipo();
                seguridad += "\n";
            }
        }
        return seguridad;
    }

    @Override
    public String toString() {
        return "\n-Empleado " + nombre +
                "\n-cedula= " + cedula +
                "\n-nombre= " + nombre;
    }


}
