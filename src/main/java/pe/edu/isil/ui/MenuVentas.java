package pe.edu.isil.ui;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import pe.edu.isil.modelo.DetalleVenta;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.Venta;
import pe.edu.isil.servicio.ServicioProductos;
import pe.edu.isil.servicio.ServicioVentas;

/** Menú de consola del módulo de ventas. */
public class MenuVentas {
    private final Scanner entrada;
    private final ServicioVentas servicio;
    private final ServicioProductos productos;

    public MenuVentas(Scanner entrada, ServicioVentas servicio, ServicioProductos productos) {
        this.entrada = entrada;
        this.servicio = servicio;
        this.productos = productos;
    }

    public void mostrar() {
        String opcion;
        do {
            System.out.println("\n=== VENTAS ===");
            System.out.println("1. Nueva venta             4. Ventas de un cliente");
            System.out.println("2. Listar ventas           5. Ventas de mayor a menor");
            System.out.println("3. Ver venta por número    6. Resumen de ventas");
            System.out.println("0. Salir");
            opcion = leer("Opción: ");
            try {
                ejecutar(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (!opcion.equals("0"));
    }

    private void ejecutar(String opcion) {
        switch (opcion) {
            case "1": nuevaVenta(); break;
            case "2": imprimir(servicio.listar()); break;
            case "3": imprimirBoleta(servicio.obtener(leer("Número (V0001): "))); break;
            case "4": imprimir(servicio.listarPorCliente(leer("DNI: "))); break;
            case "5": imprimir(servicio.listarPorTotal()); break;
            case "6": imprimirResumen(); break;
            case "0": break;
            default: System.out.println("Opción no válida.");
        }
    }

    /** Carrito de la venta: se repite hasta confirmar o cancelar. */
    private void nuevaVenta() {
        Venta venta = servicio.iniciarVenta(leer("DNI del cliente: "));
        System.out.println("Venta " + venta.getNumeroFormateado() + " para "
                + venta.getCliente().getNombre());

        boolean terminado = false;
        while (!terminado) {
            System.out.println("\n--- Venta " + venta.getNumeroFormateado() + " | "
                    + venta.getCantidadArticulos() + " art. | Total S/ "
                    + String.format("%.2f", venta.calcularTotal()) + " ---");
            System.out.println("1. Agregar producto   4. Ver detalle");
            System.out.println("2. Quitar producto    5. Confirmar venta");
            System.out.println("3. Ver productos      0. Cancelar venta");
            String opcion = leer("Opción: ");
            try {
                switch (opcion) {
                    case "1":
                        servicio.agregarProducto(venta, leer("Código: "), leerEntero("Cantidad: "));
                        System.out.println("Producto agregado.");
                        break;
                    case "2":
                        servicio.quitarProducto(venta, leer("Código: "));
                        System.out.println("Producto quitado.");
                        break;
                    case "3":
                        imprimirProductos(productos.listarPorNombre());
                        break;
                    case "4":
                        imprimirBoleta(venta);
                        break;
                    case "5":
                        servicio.confirmar(venta);
                        System.out.println("Venta registrada.");
                        imprimirBoleta(venta);
                        terminado = true;
                        break;
                    case "0":
                        System.out.println("Venta cancelada. No se descontó stock.");
                        terminado = true;
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void imprimirBoleta(Venta venta) {
        String linea = "-".repeat(64);
        System.out.println("\n" + linea);
        System.out.println("BOLETA " + venta.getNumeroFormateado() + "   Fecha: " + venta.getFecha());
        System.out.println("Cliente: " + venta.getCliente().getNombre()
                + " (DNI " + venta.getCliente().getDni() + ")");
        System.out.println(linea);
        if (venta.getDetalles().isEmpty()) {
            System.out.println("Sin productos.");
        }
        for (DetalleVenta d : venta.getDetalles()) {
            System.out.println(d);
        }
        System.out.println(linea);
        System.out.printf("%-40s S/ %9.2f%n", "Subtotal (con IGV):", venta.calcularSubtotal());
        System.out.printf("%-40s S/ %9.2f%n", "Descuento cliente:", venta.calcularDescuento());
        System.out.printf("%-40s S/ %9.2f%n", "TOTAL A PAGAR:", venta.calcularTotal());
        System.out.printf("%-40s S/ %9.2f%n", "  Op. gravada:", venta.calcularBaseImponible());
        System.out.printf("%-40s S/ %9.2f%n", "  IGV (18 %):", venta.calcularIgv());
        System.out.println(linea);
    }

    private void imprimirResumen() {
        int cantidad = servicio.listar().size();
        System.out.println("\n=== RESUMEN DE VENTAS ===");
        System.out.println("Ventas registradas: " + cantidad);
        if (cantidad == 0) {
            return;
        }
        System.out.printf("Total vendido:      S/ %.2f%n", servicio.calcularTotalVendido());
        System.out.printf("Descuentos dados:   S/ %.2f%n", servicio.calcularTotalDescuentos());
        System.out.printf("Venta promedio:     S/ %.2f%n", servicio.calcularPromedioVenta());
        System.out.printf("Venta más alta:     S/ %.2f%n", servicio.calcularVentaMayor());
        System.out.println("Unidades vendidas por producto:");
        for (Map.Entry<String, Integer> e : servicio.calcularUnidadesPorProducto().entrySet()) {
            System.out.printf("  %-30s %5d%n", e.getKey(), e.getValue());
        }
    }

    private void imprimir(List<Venta> ventas) {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas.");
        }
        for (Venta v : ventas) {
            System.out.println(v);
        }
    }

    private void imprimirProductos(List<Producto> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay productos.");
        }
        for (Producto p : lista) {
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
}
