
package pe.edu.isil.ui;

import java.util.List;
import java.util.Scanner;

import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.ClienteFrecuente;
import pe.edu.isil.servicio.ServicioClientes;

public class MenuClientes {

    private final Scanner entrada;
    private final ServicioClientes servicio;

    public MenuClientes(Scanner entrada, ServicioClientes servicio) {
        this.entrada = entrada;
        this.servicio = servicio;
    }

    public void mostrar() {
        String opcion;

        do {
            System.out.println("\n=== GESTIÓN DE CLIENTES ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar cliente por DNI");
            System.out.println("4. Buscar cliente por nombre");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Salir");

            opcion = leer("Opción: ");

            try {
                ejecutar(opcion);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (!opcion.equals("0"));
    }

    private void ejecutar(String opcion) {
        switch (opcion) {
            case "1":
                registrar();
                break;

            case "2":
                imprimir(servicio.listar());
                break;

            case "3":
                imprimir(List.of(servicio.obtener(leer("DNI: "))));
                break;

            case "4":
                imprimir(servicio.buscarPorNombre(leer("Nombre: ")));
                break;

            case "5":
                servicio.eliminar(leer("DNI: "));
                System.out.println("Cliente eliminado correctamente.");
                break;

            case "0":
                System.out.println("Saliendo del módulo...");
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }

    private void registrar() {
        String tipo = leer("Tipo (1 = regular, 2 = frecuente): ");

        if (!tipo.equals("1") && !tipo.equals("2")) {
            throw new IllegalArgumentException("Tipo no válido.");
        }

        String dni = leer("DNI: ");
        String nombre = leer("Nombre: ");
        String correo = leer("Correo: ");

        Cliente cliente;

        if (tipo.equals("1")) {
            cliente = new Cliente(dni, nombre, correo);
        } else {
            cliente = new ClienteFrecuente(dni, nombre, correo);
        }

        servicio.registrar(cliente);
        System.out.println("Cliente registrado correctamente.");
    }

    private void imprimir(List<Cliente> clientes) {

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\n=== LISTADO DE CLIENTES ===");

        for (Cliente cliente : clientes) {

            System.out.println(cliente.getDescripcion());

            double descuento = cliente.calcularDescuento(100);

            System.out.printf(
                    "Descuento en una compra de S/ 100: S/ %.2f%n",
                    descuento
            );

            System.out.println("--------------------------------");
        }
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.hasNextLine()
                ? entrada.nextLine().trim()
                : "0";
    }
}
