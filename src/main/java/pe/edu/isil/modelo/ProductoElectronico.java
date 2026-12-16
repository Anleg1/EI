package pe.edu.isil.modelo;

/** Producto electrónico con meses de garantía. */
public class ProductoElectronico extends Producto {
    private final int mesesGarantia;

    public ProductoElectronico(String codigo, String nombre, double precio, int stock,
                               int mesesGarantia) {
        super(codigo, nombre, precio, stock);
        if (mesesGarantia < 0) {
            throw new IllegalArgumentException("La garantía no puede ser negativa.");
        }
        this.mesesGarantia = mesesGarantia;
    }

    public int getMesesGarantia() { return mesesGarantia; }

    @Override
    public String getTipo() { return "Electrónico"; }

    @Override
    public String getDetalle() { return "garantía " + mesesGarantia + " meses"; }
}
