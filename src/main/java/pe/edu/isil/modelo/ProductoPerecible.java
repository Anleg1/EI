package pe.edu.isil.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Producto con vencimiento: 20 % de descuento si vence en 7 días o menos. */
public class ProductoPerecible extends Producto {
    private static final int DIAS_OFERTA = 7;
    private static final double DESCUENTO = 0.20;

    private final LocalDate fechaVencimiento;

    public ProductoPerecible(String codigo, String nombre, double precio, int stock,
                             LocalDate fechaVencimiento) {
        super(codigo, nombre, precio, stock);
        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha de vencimiento es obligatoria.");
        }
        this.fechaVencimiento = fechaVencimiento;
    }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }

    public boolean estaVencido() {
        return fechaVencimiento.isBefore(LocalDate.now());
    }

    @Override
    public double calcularPrecioVenta() {
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
        double precioNormal = super.calcularPrecioVenta();
        return dias <= DIAS_OFERTA ? redondear(precioNormal * (1 - DESCUENTO)) : precioNormal;
    }

    @Override
    public String getTipo() { return "Perecible"; }

    @Override
    public String getDetalle() {
        return (estaVencido() ? "VENCIDO el " : "vence ") + fechaVencimiento;
    }
}
