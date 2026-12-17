package pe.edu.isil;

import java.time.LocalDate;
import java.util.Scanner;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.ClienteFrecuente;
import pe.edu.isil.modelo.ProductoElectronico;
import pe.edu.isil.modelo.ProductoPerecible;
import pe.edu.isil.repositorio.RepositorioClientes;
import pe.edu.isil.repositorio.RepositorioClientesMemoria;
import pe.edu.isil.repositorio.RepositorioProductos;
import pe.edu.isil.repositorio.RepositorioProductosMemoria;
import pe.edu.isil.repositorio.RepositorioVentas;
import pe.edu.isil.repositorio.RepositorioVentasMemoria;
import pe.edu.isil.servicio.ServicioClientes;
import pe.edu.isil.servicio.ServicioProductos;
import pe.edu.isil.servicio.ServicioVentas;
import pe.edu.isil.ui.MenuClientes;
import pe.edu.isil.ui.MenuProductos;
import pe.edu.isil.ui.MenuVentas;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        RepositorioProductos repoProductos = new RepositorioProductosMemoria();
        RepositorioClientes repoClientes = new RepositorioClientesMemoria();
        RepositorioVentas repoVentas = new RepositorioVentasMemoria();

        // Servicios
        ServicioProductos servicioProductos = new ServicioProductos(repoProductos);
        ServicioClientes servicioClientes = new ServicioClientes(repoClientes);
        ServicioVentas servicioVentas = new ServicioVentas(repoVentas, servicioProductos, servicioClientes);

        // Datos iniciales de prueba para la demostración
        cargarDatosIniciales(servicioProductos, servicioClientes);

        // Menús por módulo
        MenuProductos menuProductos = new MenuProductos(entrada, servicioProductos);
        MenuClientes menuClientes = new MenuClientes(entrada, servicioClientes);
        MenuVentas menuVentas = new MenuVentas(entrada, servicioVentas, servicioProductos);

        String opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println("   SISTEMA DE GESTIÓN DE VENTAS - ISIL");
            System.out.println("==========================================");
            System.out.println("1. Módulo de Productos");
            System.out.println("2. Módulo de Clientes");
            System.out.println("3. Módulo de Ventas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.hasNextLine() ? entrada.nextLine().trim() : "0";

            switch (opcion) {
                case "1":
                    menuProductos.mostrar();
                    break;
                case "2":
                    menuClientes.mostrar();
                    break;
                case "3":
                    menuVentas.mostrar();
                    break;
                case "0":
                    System.out.println("Cerrando el sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (!opcion.equals("0"));

        entrada.close();
    }

    private static void cargarDatosIniciales(ServicioProductos productos, ServicioClientes clientes) {
        LocalDate hoy = LocalDate.now();
        productos.registrar(new ProductoElectronico("P001", "Teclado mecánico", 120.00, 12, 18));
        productos.registrar(new ProductoElectronico("P002", "Webcam Full HD", 95.00, 8, 12));
        productos.registrar(new ProductoPerecible("P003", "Café molido 250g", 18.50, 25, hoy.plusDays(60)));
        productos.registrar(new ProductoPerecible("P004", "Queso fresco 500g", 14.00, 10, hoy.plusDays(4)));
        productos.registrar(new ProductoPerecible("P005", "Jugo de naranja 1L", 6.80, 6, hoy.minusDays(1)));

        clientes.registrar(new Cliente("45891234", "Valeria Mendoza", "valeria.mendoza@correo.com"));
        clientes.registrar(new ClienteFrecuente("72345619", "Diego Salazar", "diego.salazar@correo.com"));
        clientes.registrar(new ClienteFrecuente("70918273", "Camila Vargas", "camila.vargas@correo.com"));
    }
}