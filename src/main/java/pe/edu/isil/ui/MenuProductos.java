package pe.edu.isil.ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.ProductoElectronico;
import pe.edu.isil.modelo.ProductoPerecible;
import pe.edu.isil.servicio.ServicioProductos;

/** Menú de consola del módulo de productos. */
public class MenuProductos {
    private final Scanner entrada;
    private final ServicioProductos servicio;

    public MenuProductos(Scanner entrada, ServicioProductos servicio) {
        this.entrada = entrada;
        this.servicio = servicio;
    }

    public void mostrar() {
        String opcion;
        do {
            System.out.println("\n=== PRODUCTOS ===");
            System.out.println("1. Registrar          5. Actualizar precio");
            System.out.println("2. Listar por nombre  6. Aumentar stock");
            System.out.println("3. Listar por precio  7. Eliminar");
            System.out.println("4. Buscar por nombre  8. Valor del inventario");
            System.out.println("0. Salir");
            opcion = leer("Opción: ");
            try {
                ejecutar(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
            } catch (DateTimeParseException e) {
                System.out.println("Error: use la fecha como AAAA-MM-DD.");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (!opcion.equals("0"));
    }

    private void ejecutar(String opcion) {
        switch (opcion) {
            case "1": registrar(); break;
            case "2": imprimir(servicio.listarPorNombre()); break;
            case "3": imprimir(servicio.listarPorPrecio()); break;
            case "4": imprimir(servicio.buscarPorNombre(leer("Nombre: "))); break;
            case "5":
                servicio.actualizarPrecio(leer("Código: "), leerDecimal("Nuevo precio sin IGV: "));
                System.out.println("Precio actualizado.");
                break;
            case "6":
                servicio.aumentarStock(leer("Código: "), leerEntero("Cantidad: "));
                System.out.println("Stock actualizado.");
                break;
            case "7":
                servicio.eliminar(leer("Código: "));
                System.out.println("Producto eliminado.");
                break;
            case "8":
                System.out.printf("Valor sin IGV: S/ %.2f%n", servicio.calcularValorInventario());
                break;
            case "0": break;
            default: System.out.println("Opción no válida.");
        }
    }

    private void registrar() {
        String tipo = leer("Tipo (1 = perecible, 2 = electrónico): ");
        if (!tipo.equals("1") && !tipo.equals("2")) {
            throw new IllegalArgumentException("Tipo no válido.");
        }
        String codigo = leer("Código (P001): ");
        String nombre = leer("Nombre: ");
        double precio = leerDecimal("Precio sin IGV: ");
        int stock = leerEntero("Stock: ");
        Producto producto;
        if (tipo.equals("1")) {
            LocalDate fecha = LocalDate.parse(leer("Vencimiento (AAAA-MM-DD): "));
            producto = new ProductoPerecible(codigo, nombre, precio, stock, fecha);
        } else {
            producto = new ProductoElectronico(codigo, nombre, precio, stock,
                    leerEntero("Meses de garantía: "));
        }
        servicio.registrar(producto);
        System.out.println("Producto registrado.");
    }

    private void imprimir(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        // Si se cierra la entrada, se sale del menú
        return entrada.hasNextLine() ? entrada.nextLine().trim() : "0";
    }

    private int leerEntero(String mensaje) {
        return Integer.parseInt(leer(mensaje));
    }

    private double leerDecimal(String mensaje) {
        return Double.parseDouble(leer(mensaje).replace(',', '.'));
    }
}
