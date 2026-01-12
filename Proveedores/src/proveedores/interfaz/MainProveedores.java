package proveedores.interfaz;

import proveedores.negocio.ClienteEmpresa;
import proveedores.negocio.ProveedoSaaS;
import proveedores.negocio.ProveedorCloud;
import proveedores.negocio.ProveedorPasarelasPago;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainProveedores {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<ClienteEmpresa> clientes = new ArrayList<>();

        int opc = 0;

        do {
            System.out.println("MENU");
            System.out.println("1.- Agregar Cliente");
            System.out.println("2.- Agregar Proveedor ClouD");
            System.out.println("3.- Agregar Proveedor SaaS");
            System.out.println("4.- Agregar Proveedor Pasarela Pago");
            System.out.println("5.- Crear contrato para un proveedor (de un cliente)");
            System.out.println("6.- Verificar si un cliente tiene proveedor de un tipo");
            System.out.println("7.- Listar contratos activos de un cliente");
            System.out.println("8.- Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero de opcion.");
                opc = -1;
            }

            switch (opc) {

                case 1: {
                    System.out.println("Agregar Cliente");
                    System.out.print("Nombre del cliente: ");
                    String nombreCliente = sc.nextLine();

                    try {
                        boolean existe = false;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                existe = true;
                                break;
                            }
                        }
                        if (existe) throw new Exception("Ya existe un cliente con ese nombre");

                        ClienteEmpresa nuevo = new ClienteEmpresa();
                        nuevo.setNombreCliente(nombreCliente);
                        clientes.add(nuevo);

                        System.out.println("Cliente agregado correctamente.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 2: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado. Cree el cliente primero.");

                        System.out.println("Agregar Proveedor Cloud");
                        System.out.print("Nombre proveedor: ");
                        String nombreProveedor = sc.nextLine();
                        System.out.print("País: ");
                        String pais = sc.nextLine();

                        cliente.contratarProveedor(new ProveedorCloud(nombreProveedor, pais));
                        System.out.println("Proveedor Cloud agregado al cliente: " + cliente.getNombreCliente());

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 3: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado. Cree el cliente primero.");

                        System.out.println("Agregar Proveedor SaaS");
                        System.out.print("Nombre proveedor: ");
                        String nombreProveedor = sc.nextLine();
                        System.out.print("País: ");
                        String pais = sc.nextLine();

                        cliente.contratarProveedor(new ProveedoSaaS(nombreProveedor, pais));
                        System.out.println("Proveedor SaaS agregado al cliente: " + cliente.getNombreCliente());

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 4: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado. Cree el cliente primero.");

                        System.out.println("Agregar Proveedor Pasarela Pago");
                        System.out.print("Nombre proveedor: ");
                        String nombreProveedor = sc.nextLine();
                        System.out.print("País: ");
                        String pais = sc.nextLine();

                        cliente.contratarProveedor(new ProveedorPasarelasPago(nombreProveedor, pais));
                        System.out.println("Proveedor Pasarela agregado al cliente: " + cliente.getNombreCliente());

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 5: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado.");

                        System.out.println("Crear contrato");
                        System.out.print("Nombre del proveedor: ");
                        String nombreProveedor = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = Double.parseDouble(sc.nextLine());
                        if (precio <= 0) throw new Exception("El precio debe ser mayor a 0");

                        System.out.print("Duración en meses: ");
                        int meses = Integer.parseInt(sc.nextLine());
                        if (meses <= 0) throw new Exception("La duración debe ser mayor a 0");

                        cliente.crearContratoProveedor(nombreProveedor, precio, meses);
                        System.out.println("Contrato creado para el cliente: " + cliente.getNombreCliente());

                    } catch (NumberFormatException e) {
                        System.out.println("precio/meses deben ser numéricos.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 6: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado.");

                        System.out.println("Verificar tipo de proveedor");
                        System.out.print("Tipo (ProveedorCloud / ProveedorSaaS / ProveedorPasarelasPago): ");
                        String tipo = sc.nextLine();

                        boolean tiene = cliente.verificarTipoProveedor(tipo);
                        System.out.println("¿Tiene proveedor de ese tipo? " + tiene);

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 7: {
                    try {
                        if (clientes.isEmpty()) throw new Exception("No hay clientes registrados. Agregue un cliente primero.");

                        System.out.print("Nombre del cliente: ");
                        String nombreCliente = sc.nextLine();

                        ClienteEmpresa cliente = null;
                        for (ClienteEmpresa c : clientes) {
                            if (c.getNombreCliente() != null && c.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) throw new Exception("Cliente no encontrado.");

                        System.out.println("Contratos activos");
                        System.out.println(cliente.listarContratosActivos());

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 8:
                    System.out.println("Saliendo del Programa");
                    break;

                default:
                    if (opc != -1) System.out.println("Opción no válida.");
            }

        } while (opc != 8);
    }
}
