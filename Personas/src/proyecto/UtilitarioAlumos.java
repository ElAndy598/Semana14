package proyecto;

import java.util.ArrayList;
import java.util.List;

public class UtilitarioAlumos {
    private List<Alumno> alumnos;
    private List<Profesor> profesores;

    public UtilitarioAlumos() {
        alumnos = new ArrayList<>();
        profesores = new ArrayList<>();
    }

    public String listarAlumnosPregrados(){
        StringBuilder sb = new StringBuilder(); //el string concatenar objeto
        for(Alumno a : alumnos){ //recorrer la lista valida que el objeto pertemezca a la subclase devuelve boolena
            if(a instanceof AlumnoPregrado){//si a pertencea a la subclase entonce true
                AlumnoPregrado ap = (AlumnoPregrado) a;//verifica la herencia
                sb.append(ap);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String listarAlumnosMagister(){
        StringBuilder sb = new StringBuilder(); //el string concatenar objeto
        for(Alumno a : alumnos){ //recorrer la lista valida que el objeto pertemezca a la subclase devuelve boolena
            if(a instanceof AlumnoMagister){//si a pertencea a la subclase entonce true
                AlumnoMagister am = (AlumnoMagister) a;//verifica la herencia
                sb.append(am);
                sb.append("\n");
            }
        }
        return sb.toString();
    }


    public List<Profesor> listarProfesores(String cedula){
        List<Profesor> busqueda = new ArrayList<>();
        for(Profesor p : profesores){
            if(p.getCedula().equals(cedula) ){
                busqueda.add(p);
            }
        }
        return busqueda;
    }


}
