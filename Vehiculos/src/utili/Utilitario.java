package utili;

import negocio.Automovil;
import negocio.Motocicleta;
import negocio.Propietario;
import negocio.Vehiculo;
import java.util.ArrayList;
import java.util.List;

public class Utilitario {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;
    public Utilitario(){
        propietarios = new ArrayList<>();
        vehiculos = new ArrayList<>();
    }

    public void agregarPropietario(String cedula, String nombre, String telefono) throws Exception{
        Propietario pr = getPropietario(cedula);
        if(pr == null) {
            propietarios.add(new Propietario(cedula, nombre, telefono));
        }else {
            throw new Exception("El propietario ya existe");
        }
    }

    public void agregarAuto(Propietario duenio, int anio, String modelo,
                            String marca, String traccion, String tipo) throws Exception {
        if (duenio == null) {
            throw new Exception("El propietario no existe");
        }
        vehiculos.add(new Automovil(duenio, anio, modelo, marca, traccion, tipo));
    }

    public void agregarMoto(Propietario duenio, int anio, String modelo,
                            String marca, double altura, String arranque) throws Exception {
        if (duenio == null) {
            throw new Exception("El propietario no existe");
        }
        vehiculos.add(new Motocicleta(duenio, anio, modelo, marca, altura, arranque));
    }

    public Propietario getPropietario(String cedula){
        for(Propietario p : propietarios ){
            if(p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    //buscar vehiculos por marca

    public List<Vehiculo> buscarVehiculosMarca(String marca) throws Exception{
        if(vehiculos.isEmpty()){
            throw new Exception("El vehiculo no existe");
        }

        List<Vehiculo> busqueda = new ArrayList<>();
        for(Vehiculo v: vehiculos){
            if(v.getMarca().equalsIgnoreCase(marca)){
                busqueda.add(v);
            }
        }
        if(busqueda.isEmpty()){
            throw new Exception ("No hay vehiculos registrados con la marca: " + marca);
        }
        return busqueda;
    }
//este hicimos en clase
    //public String listaVehiculos() throws Exception{
        //if(propietarios.isEmpty()){
//            throw new Exception("No hay vehiculos registrados actualmente");
 //       }
   //     String aux = "";//ya etsa el string y esta vacio
     //   for (int i = 0; i<vehiculos.size(); i++){
       //     aux += vehiculos.get(i);
         //   aux += "\n";
        //}
        //return aux;
    //}

    //hice este para que al momento de mostrar en la consola se logren diferencia motos de autos

    public String listaVehiculos() throws Exception {
        if (vehiculos.isEmpty()) {
            throw new Exception("No hay vehículos registrados");
        }

        StringBuilder sb = new StringBuilder();

        sb.append("Lsitado de Automoviles registrados: \n");
        for (Vehiculo v : vehiculos) {
            if (v instanceof Automovil) {
                sb.append("- Marca: ").append(v.getMarca()).append("\n");
                sb.append("  Modelo: ").append(v.getModelo()).append("\n");
                sb.append("  Año: ").append(v.getAnio()).append("\n");
                sb.append("  Dueño: ").append(v.getDuenio().getNombre())
                        .append(" (").append(v.getDuenio().getCedula()).append(")\n");
                Automovil a = (Automovil) v;
                sb.append("  Tracción: ").append(a.getTraccion()).append("\n");
                sb.append("  Tipo: ").append(a.getTipo()).append("\n");
                sb.append("-----------------------------\n");
            }
        }

        sb.append("\nListado de motos registrdas\n");
        for (Vehiculo v : vehiculos) {
            if (v instanceof Motocicleta) {
                sb.append("- Marca: ").append(v.getMarca()).append("\n");
                sb.append("  Modelo: ").append(v.getModelo()).append("\n");
                sb.append("  Año: ").append(v.getAnio()).append("\n");
                sb.append("  Dueño: ").append(v.getDuenio().getNombre())
                        .append(" (").append(v.getDuenio().getCedula()).append(")\n");
                Motocicleta m = (Motocicleta) v;
                sb.append("  Altura: ").append(m.getAltura()).append("\n");
                sb.append("  Arranque: ").append(m.getArranque()).append("\n");
                sb.append("-----------------------------\n");
            }
        }

        return sb.toString();
    }


    public String listarNombreAnioArranqueMotoMarca(String marca) throws Exception{
        if(vehiculos.isEmpty()){
            throw new Exception("No hay vehiculos registrados actualmente");
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<vehiculos.size(); i++){
            if(vehiculos.get(i).getMarca().equalsIgnoreCase(marca)){
                if(vehiculos.get(i) instanceof Motocicleta) {
                    Motocicleta m = (Motocicleta) vehiculos.get(i);
                    sb.append("Nombre: " + m.getDuenio().getNombre() + "\n");
                    sb.append("Anio: " + m.getAnio() + "\n");
                    sb.append("Arranque: " + m.getArranque() + "\n");
                    sb.append("Altura: " + m.getAltura() + "\n");
                    sb.append("\n");
                    sb.append("-----------------------------\n");

                }
            }
            if(sb.length() == 0){
                throw new Exception("No hay motos registradas con la marca: " + marca);
            }
        }
        return sb.toString();
    }

    public String listarAutomoviles () throws Exception{
        if(vehiculos.isEmpty()){
            throw new Exception("No hay vehiculos registrados actualmente");
        }
        StringBuilder sb = new StringBuilder();
        for(Vehiculo v: vehiculos){
            if(v instanceof Automovil){
                Automovil a = (Automovil) v;
                sb.append(a);
                sb.append("\n");
            }
        }
        if(sb.length() == 0){
            throw new Exception("Todavia no se han registrado automoviles en el sistema");
        }
        return sb.toString();
    }

    public String listaPropietarios() throws Exception{
        if (propietarios.isEmpty()){
            throw new Exception("No existen propietarios registrados actualmente");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i<propietarios.size(); i++){
            sb.append(propietarios.get(i).toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public int matricula(String cedula, String marca, int anio) throws Exception{
        if(vehiculos.isEmpty()){
            throw new Exception("No hay vehiculos registrados actualmente");
        }
        Propietario p = getPropietario(cedula);
        if(p == null){
            throw new Exception("El propietario no existe");
        }
        for (Vehiculo v : vehiculos) {
                if(v.getMarca().equalsIgnoreCase(marca)&& v.getDuenio().getCedula().equals(cedula) && v.getAnio() == anio){
                    return v.matricula();
                }
        }
        throw new Exception("No exixten vehiculos con las caracteristicas ingresadas");
    }


}
