package pe.edu.isil;

import java.time.LocalDate;
import java.util.Scanner;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.ClienteFrecuente;
import pe.edu.isil.modelo.ProductoElectronico;
import pe.edu.isil.modelo.ProductoPerecible;
import pe.edu.isil.repositorio.RepositorioClientesMemoria;
import pe.edu.isil.repositorio.RepositorioProductosMemoria;
import pe.edu.isil.repositorio.RepositorioVentasMemoria;
import pe.edu.isil.servicio.ServicioClientes;
import pe.edu.isil.servicio.ServicioProductos;
import pe.edu.isil.servicio.ServicioVentas;
import pe.edu.isil.ui.MenuVentas;

/**
 * Prueba del módulo de ventas. Como los repositorios aún están en memoria,
 * carga algunos productos y clientes de ejemplo para poder vender.
 */
public class MainVentas {
    public static void main(String[] args) {
        ServicioProductos productos = new ServicioProductos(new RepositorioProductosMemoria());
        ServicioClientes clientes = new ServicioClientes(new RepositorioClientesMemoria());
        ServicioVentas ventas = new ServicioVentas(new RepositorioVentasMemoria(), productos, clientes);

        cargarDatosDePrueba(productos, clientes);

        new MenuVentas(new Scanner(System.in), ventas, productos).mostrar();
    }

    private static void cargarDatosDePrueba(ServicioProductos productos, ServicioClientes clientes) {
        LocalDate hoy = LocalDate.now();
        productos.registrar(new ProductoElectronico("P001", "Audífonos Bluetooth", 80.00, 15, 12));
        productos.registrar(new ProductoElectronico("P002", "Mouse inalámbrico", 45.50, 20, 6));
        productos.registrar(new ProductoPerecible("P003", "Leche entera 1L", 4.20, 50, hoy.plusDays(30)));
        productos.registrar(new ProductoPerecible("P004", "Yogurt fresa 1L", 7.90, 10, hoy.plusDays(3)));
        productos.registrar(new ProductoPerecible("P005", "Pan de molde", 6.50, 8, hoy.minusDays(2)));

        clientes.registrar(new Cliente("12345678", "Ana Torres", "ana.torres@correo.com"));
        clientes.registrar(new ClienteFrecuente("87654321", "Luis Ramos", "luis.ramos@correo.com"));
    }
}
