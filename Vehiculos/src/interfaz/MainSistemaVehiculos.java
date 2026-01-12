package interfaz;

import negocio.Propietario;
import negocio.Vehiculo;
import utili.Utilitario;

import java.util.List;
import java.util.Scanner;

public class MainSistemaVehiculos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Utilitario u = new Utilitario();

        String marca, modelo, traccion, tipo, cedula, nombre, telefono, arranque;
        int anio, opc = 0;
        double altura;

        do {
            menu();
            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opc = -1;
            }

            switch (opc) {

                case 1: {
                    System.out.println("1.- Agregar Propietario");
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre del propietario:");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese el telefono del propietario:");
                    telefono = sc.nextLine();
                    try {
                        u.agregarPropietario(cedula, nombre, telefono);
                        System.out.println("Propietario registrado de manrea correcta");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 2: {
                    System.out.println("2.- Agregar Automovil");
                    System.out.println("Ingrese la cedula del propietario registrado: ");
                    cedula = sc.nextLine();
                    Propietario p = u.getPropietario(cedula);
                    try {
                        if (p == null) {
                            throw new Exception("No existe el propietario, revise la cedula ingrwsada");
                        }
                        System.out.println("Ingrese la marca:");
                        marca = sc.nextLine();
                        System.out.println("Ingrese el modelo:");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese el anio:");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese la traccion");
                        traccion = sc.nextLine();
                        System.out.println("Ingrese el tipo:");
                        tipo = sc.nextLine();
                        u.agregarAuto(p, anio, modelo, marca, traccion, tipo);
                        System.out.println("Automóvil agregado correctamente");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 3: {
                    System.out.println("3.- Agregar Motocicleta");
                    System.out.println("Ingrese la cedula del propietario registrado: ");
                    cedula = sc.nextLine();
                    Propietario p = u.getPropietario(cedula);
                    try {
                        if (p == null) {
                            throw new Exception("No existe el propietario, revise la cédula ingresada");
                        }
                        System.out.println("Ingrese la marca:");
                        marca = sc.nextLine();
                        System.out.println("Ingrese el modelo:");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese el anio:");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese la altura:");
                        altura = Double.parseDouble(sc.nextLine());
                        System.out.println("Ingrese el arranque:");
                        arranque = sc.nextLine();
                        u.agregarMoto(p, anio, modelo, marca, altura, arranque);
                        System.out.println("Motocicleta agregada");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 4: {
                    System.out.println("4.- Buscar vehiculos por marca");
                    System.out.println("Ingrese la marca de vehiculo a buscar: ");
                    marca = sc.nextLine();
                    try {
                        List<Vehiculo> buscar = u.buscarVehiculosMarca(marca);
                        for (Vehiculo v : buscar) {
                            System.out.println(v);
                            System.out.println("\n");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 5: {
                    System.out.println("5.- Listar Vehiculos: ");
                    try {
                        System.out.println(u.listaVehiculos());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 6: {
                    System.out.println("6.- listar Propietarios");
                    try {
                        System.out.println(u.listaPropietarios());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 7: {
                    System.out.println();
                    System.out.println("Listado de Automoviles");
                    try {
                        System.out.println(u.listarAutomoviles());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 8: {
                    System.out.println("8.-Listar motos por marca");
                    System.out.println("Ingrese la marca de la moto");
                    marca = sc.nextLine();
                    try {
                        System.out.println(u.listarNombreAnioArranqueMotoMarca(marca));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 9: {
                    System.out.println("9.- Matricular Vehiculo");
                    System.out.println("Ingrese la cedula del propietario:");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese marca del auto: ");
                    marca = sc.nextLine();
                    System.out.println("Ingrese el anio: ");
                    anio = Integer.parseInt(sc.nextLine());
                    try {
                        int valor = u.matricula(cedula, marca, anio);
                        System.out.println("Matriculación: " + valor);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 10: {
                    System.out.println("Saliendo");
                } break;

                default: {
                    System.out.println("Opción inválida");
                } break;
            }

        } while (opc != 10);
    }

    public static void menu() {
        System.out.println("\n");
        System.out.println("1.- Agregar Propietario");
        System.out.println("2.- Agregar Automovil");
        System.out.println("3.- Agregar Motocicleta");
        System.out.println("4.- Buscar vehículos por marca");
        System.out.println("5.- Listar vehículos");
        System.out.println("6.- Listar propietarios");
        System.out.println("7.- Listar automoviles");
        System.out.println("8.- Listar motos por marca");
        System.out.println("9.- Matricular vehiculo");
        System.out.println("10.- Salir");
        System.out.println("Elija una opcion: ");
    }
}
