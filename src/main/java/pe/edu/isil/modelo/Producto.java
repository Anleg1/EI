package pe.edu.isil.modelo;

/** Clase base de todos los productos. Es abstracta: solo se crean sus hijas. */
public abstract class Producto {
    public static final double IGV = 0.18;

    private final String codigo;
    private String nombre;
    private double precio; // precio base, sin IGV
    private int stock;

    protected Producto(String codigo, String nombre, double precio, int stock) {
        if (codigo == null || !codigo.trim().toUpperCase().matches("P\\d{3}")) {
            throw new IllegalArgumentException("El código debe tener el formato P001.");
        }
        this.codigo = codigo.trim().toUpperCase();
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3) {
            throw new IllegalArgumentException("El nombre debe tener al menos 3 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public void setPrecio(double precio) {
        if (!Double.isFinite(precio) || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        this.precio = redondear(precio);
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    /** Precio final con IGV. Las hijas pueden sobrescribirlo (polimorfismo). */
    public double calcularPrecioVenta() {
        return redondear(precio * (1 + IGV));
    }

    public abstract String getTipo();

    public abstract String getDetalle();

    protected static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s | %-20s | %-11s | S/ %8.2f | stock: %3d | %s",
                codigo, nombre, getTipo(), calcularPrecioVenta(), stock, getDetalle());
    }
}
