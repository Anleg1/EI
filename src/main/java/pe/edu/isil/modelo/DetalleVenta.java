package pe.edu.isil.modelo;

/**
 * Línea de una venta: un producto, cuántas unidades y a qué precio se vendió.
 * El precio unitario se guarda al momento de la venta (ya incluye IGV y, si
 * corresponde, el descuento del perecible), así no cambia si luego se
 * actualiza el precio del producto.
 */
public class DetalleVenta {
    private final Producto producto;
    private int cantidad;
    private final double precioUnitario;

    /** Se usa al vender: toma el precio de venta actual del producto. */
    public DetalleVenta(Producto producto, int cantidad) {
        this(producto, cantidad, producto == null ? 0 : producto.calcularPrecioVenta());
    }

    /** Se usa al leer una venta guardada (por ejemplo, desde la base de datos). */
    public DetalleVenta(Producto producto, int cantidad, double precioUnitario) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }
        if (!Double.isFinite(precioUnitario) || precioUnitario <= 0) {
            throw new IllegalArgumentException("El precio unitario debe ser mayor que 0.");
        }
        validarCantidad(cantidad);
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }

    /** Suma unidades cuando el mismo producto se agrega otra vez a la venta. */
    void aumentarCantidad(int unidades) {
        validarCantidad(unidades);
        this.cantidad = Math.addExact(this.cantidad, unidades);
    }

    public double calcularSubtotal() {
        return Math.round(precioUnitario * cantidad * 100.0) / 100.0;
    }

    private static void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }
    }

    @Override
    public String toString() {
        return String.format("%s | %-20s | %4d x S/ %8.2f = S/ %9.2f",
                producto.getCodigo(), producto.getNombre(), cantidad,
                precioUnitario, calcularSubtotal());
    }
}
