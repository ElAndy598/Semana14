package proyecto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UtilitarioAlumos u = new UtilitarioAlumos();
        Scanner sc = new Scanner(System.in);
        int opc, horas;
        String nombre,universidad,carrera,cedula,tesis,especialidad;
        List<Persona> perso = new ArrayList<Persona>();
        do{
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1:{
                    System.out.println("LISTADO");

                    System.out.println(u.listarAlumnosMagister());
                    System.out.println(u.listarAlumnosPregrados());
                }break;
                case 2:{
                    System.out.println("Ingrese el nombre");
                    nombre=sc.nextLine();
                    System.out.println("Ingrese el cedula");
                    cedula=sc.nextLine();
                    System.out.println("Ingrese el universidad");
                    universidad=sc.nextLine();
                    System.out.println("Ingrese el carrera");
                    carrera=sc.nextLine();
                    perso.add(new AlumnoPregrado(nombre,cedula,universidad,carrera));
                }break;
                case 3:{
                    System.out.println("Ingrese el nombre");
                    nombre=sc.nextLine();
                    System.out.println("Ingrese el cedula");
                    cedula=sc.nextLine();
                    System.out.println("Ingrese el universidad");
                    universidad=sc.nextLine();
                    System.out.println("Ingrese la tesis");
                    tesis=sc.nextLine();
                    perso.add(new AlumnoMagister(nombre,cedula,universidad,tesis));
                }break;
                case 4:{
                    System.out.println("Ingrese el nombre");
                    nombre=sc.nextLine();
                    System.out.println("Ingrese el cedula");
                    cedula=sc.nextLine();
                    System.out.println("Ingrese la especialidad");
                    especialidad=sc.nextLine();
                    System.out.println("Ingrese las horas");
                    horas=Integer.parseInt(sc.nextLine());;
                    perso.add(new ProfesorHora(nombre,cedula,especialidad,horas));
                }break;
                case 5:{
                    System.out.println("Alumnos Pregrados: ");
                    System.out.println(u.listarAlumnosPregrados());
                }break;
                case 6:{
                    System.out.println("Alumnos Magister: ");
                    System.out.println(u.listarAlumnosMagister());
                }break;
                case 7:{
                    System.out.println("Ingrese la cedula del profesor: ");
                    cedula=sc.nextLine();
                    System.out.println(u.listarProfesores(cedula));
                    System.out.println("Ingrese las horas de trabajo a la semana: ");
                    horas = sc.nextInt();
                    sc.nextLine();


                }break;
                case 8:{

                }break;
                default:
                    System.out.println("No es una opcion valida");
            }
        }while(opc != 8);
    }
    public static void menu() {
        System.out.println("\nOPCION");
        System.out.println("1.- Mostrar listado");
        System.out.println("2.- Ingresar Alumno pregrado");
        System.out.println("3.- Ingresar Alumno magister");
        System.out.println("4.- Ingresar Profesor hora");
        System.out.println("5.- Mostrar Alumnos Pregrado");
        System.out.println("6.- Mostrar Alumnos Magister");
        System.out.println("7. Mostar Informacion del profesor Profesor");
        System.out.println("8. Salir");
    }


}