package pe.edu.isil.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Venta a un cliente. Agrupa sus detalles (composición: un detalle no existe
 * sin su venta) y calcula subtotal, descuento, total e IGV.
 */
public class Venta {
    private final int numero;
    private final LocalDate fecha;
    private final Cliente cliente;
    private final List<DetalleVenta> detalles = new ArrayList<>();

    public Venta(int numero, LocalDate fecha, Cliente cliente) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de venta debe ser mayor que 0.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio.");
        }
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    public int getNumero() { return numero; }
    public LocalDate getFecha() { return fecha; }
    public Cliente getCliente() { return cliente; }

    /** Número con formato de comprobante: 1 -> V0001. */
    public String getNumeroFormateado() {
        return String.format("V%04d", numero);
    }

    /** Lista de solo lectura: los detalles se cambian con agregar/quitar. */
    public List<DetalleVenta> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    /** Si el producto ya está en la venta, suma la cantidad en la misma línea. */
    public void agregarDetalle(Producto producto, int cantidad) {
        DetalleVenta existente = buscarDetalle(producto == null ? null : producto.getCodigo());
        if (existente != null) {
            existente.aumentarCantidad(cantidad);
        } else {
            detalles.add(new DetalleVenta(producto, cantidad));
        }
    }

    /** Se usa al reconstruir una venta guardada, con el precio histórico. */
    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle es obligatorio.");
        }
        detalles.add(detalle);
    }

    public boolean quitarDetalle(String codigo) {
        DetalleVenta detalle = buscarDetalle(codigo);
        return detalle != null && detalles.remove(detalle);
    }

    /** Unidades de un producto que ya están en la venta (0 si no está). */
    public int getCantidadDe(String codigo) {
        DetalleVenta detalle = buscarDetalle(codigo);
        return detalle == null ? 0 : detalle.getCantidad();
    }

    public int getCantidadArticulos() {
        int total = 0;
        for (DetalleVenta d : detalles) {
            total += d.getCantidad();
        }
        return total;
    }

    /** Suma de los subtotales (precios con IGV). */
    public double calcularSubtotal() {
        double suma = 0;
        for (DetalleVenta d : detalles) {
            suma += d.calcularSubtotal();
        }
        return redondear(suma);
    }

    /**
     * Polimorfismo: un Cliente devuelve 0 y un ClienteFrecuente el 10 %.
     * La venta no necesita saber de qué tipo es el cliente.
     */
    public double calcularDescuento() {
        return redondear(cliente.calcularDescuento(calcularSubtotal()));
    }

    public double calcularTotal() {
        return redondear(calcularSubtotal() - calcularDescuento());
    }

    /** Parte del total sin IGV (el total ya incluye el 18 %). */
    public double calcularBaseImponible() {
        return redondear(calcularTotal() / (1 + Producto.IGV));
    }

    public double calcularIgv() {
        return redondear(calcularTotal() - calcularBaseImponible());
    }

    private DetalleVenta buscarDetalle(String codigo) {
        if (codigo == null) {
            return null;
        }
        String buscado = codigo.trim().toUpperCase();
        for (DetalleVenta d : detalles) {
            if (d.getProducto().getCodigo().equals(buscado)) {
                return d;
            }
        }
        return null;
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %-20s | %3d art. | S/ %9.2f",
                getNumeroFormateado(), fecha, cliente.getNombre(),
                getCantidadArticulos(), calcularTotal());
    }
}
