package abstractas.interfaz;

import abstractas.negocio.Empleado;
import abstractas.utilitayo.Utili;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Empleado> lista = new ArrayList<>();
        Utili u = new Utili(lista);

        Scanner sc = new Scanner(System.in);

        String cedula, nombre, token, patronRostro, huella, dato;
        int opc = 0, nivelSeguridad, umbral;

        do {
            menu();
            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero de opcion: ");
                opc = -1;
            }

            switch (opc) {

                case 1: {
                    System.out.println("Agregar Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nombre del empleado: ");
                    nombre = sc.nextLine();
                    try {
                        u.agregarEmpleado(cedula, nombre);
                        System.out.println("EL EMPLEADO SE AGREGÓ CORRECTAMENTE");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 2: {
                    System.out.println("Agregar Token Seguridad");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        // valida cédula; si es inválida lanza excepción y NO pide más datos
                        u.validarEmpleadoPorCedula(cedula);

                        System.out.print("Ingrese el token: ");
                        token = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());

                        u.agregarMetodoAutenticacionToken(cedula, token, nivelSeguridad);
                        System.out.println("El token se registró correctamente");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 3: {
                    System.out.println("Agregar Reconocimiento Facial");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        System.out.print("Ingrese el patrón de rostro: ");
                        patronRostro = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());

                        u.agregarMetodoAutenticacionRostro(cedula, patronRostro, nivelSeguridad);
                        System.out.println("El patrón de rostro se registró correctamente");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 4: {
                    System.out.println("Agregar Reconocimiento Digital (Huella)");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        System.out.print("Ingrese la huella: ");
                        huella = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());

                        u.agregarMetodoAutenticacionHuella(cedula, huella, nivelSeguridad);
                        System.out.println("La huella se registró correctamente");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 5: {
                    System.out.println("Mostrar Datos de Empleados");
                    try {
                        System.out.println(u.listarEmpleados());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 6: {
                    System.out.println("Buscar Empleado y Mostrar Cantidad de Autenticaciones");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int cantHuella = u.cantidadAutenticacionHuella(cedula);
                        int cantToken = u.cantidadAutenticacionToken(cedula);
                        int cantRostro = u.cantidadAutenticacionRostro(cedula);
                        System.out.println("Cantidad Huella: " + cantHuella);
                        System.out.println("Cantidad Token: " + cantToken);
                        System.out.println("Cantidad Rostro: " + cantRostro);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 7: {
                    System.out.println("Total Métodos Autenticación de un Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int cantHuella = u.cantidadAutenticacionHuella(cedula);
                        int cantToken = u.cantidadAutenticacionToken(cedula);
                        int cantRostro = u.cantidadAutenticacionRostro(cedula);
                        int total = cantHuella + cantToken + cantRostro;
                        System.out.println("Total métodos de autenticación: " + total);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 8: {
                    System.out.println("Total Métodos Huella de un Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int ch = u.cantidadAutenticacionHuella(cedula);
                        System.out.println("Total métodos de huella: " + ch);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 9: {
                    System.out.println("Total Métodos Token de un Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int ct = u.cantidadAutenticacionToken(cedula);
                        System.out.println("Total métodos de token: " + ct);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 10: {
                    System.out.println("Total Métodos Facial de un Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int cr = u.cantidadAutenticacionRostro(cedula);
                        System.out.println("Total métodos de rostro: " + cr);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 11: {
                    System.out.println("Total Métodos con nivel mayor al umbral");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el umbral de seguridad: ");
                    umbral = Integer.parseInt(sc.nextLine());

                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        int total = u.cantidadMetodosMayorUmbral(cedula, umbral);
                        System.out.println("Cantidad de métodos con nivel mayor a " + umbral + "= " + total);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 12: {
                    System.out.println("Autenticar Empleado");
                    System.out.print("Ingrese la cédula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el dato de autenticación: ");
                    dato = sc.nextLine();
                    try {
                        u.validarEmpleadoPorCedula(cedula);

                        boolean ok = u.autenticar(cedula, dato);
                        if (ok) {
                            System.out.println("Autenticación correcta");
                        } else {
                            System.out.println("Autenticación fallida");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 13: {
                    System.out.println("Saliendo del sistema...");
                    break;
                }

                default:
                    System.out.println("No es una opción válida");
            }

        } while (opc != 13);
    }

    public static void menu() {
        System.out.println("\n---------------------OPCION---------------------");
        System.out.println("1.- Agregar Empleado");
        System.out.println("2.- Agregar Token Seguridad");
        System.out.println("3.- Agregrar Reconocimiento Facial");
        System.out.println("4.- Agregar Reconocimiento Digitial");
        System.out.println("5.- Mostrar Datos de Empleados (todos)");
        System.out.println("6.- Buscar Empleado y Mostrar Datos");
        System.out.println("7.- Total Metodos Autenticación Empleado");
        System.out.println("8.- Total Metodos Huella Empleado");
        System.out.println("9.- Total Metodos Token Empleado");
        System.out.println("10.- Total Metodos Facial Empleado");
        System.out.println("11.- Total Metodos Mayor al Umbral de Empleado");
        System.out.println("12.- Autenticar Empleado");
        System.out.println("13. Salir");
        System.out.print("Elija una opción: ");
    }
}

