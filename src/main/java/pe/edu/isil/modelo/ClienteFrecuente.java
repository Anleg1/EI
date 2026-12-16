
package pe.edu.isil.modelo;

public class ClienteFrecuente extends Cliente {

    private static final double PORCENTAJE_DESCUENTO = 0.10;

    public ClienteFrecuente(String dni, String nombre, String correo) {
        super(dni, nombre, correo);
    }

    @Override
    public double calcularDescuento(double monto) {
        if (!Double.isFinite(monto) || monto < 0) {
            throw new IllegalArgumentException(
                    "El monto debe ser válido y no negativo."
            );
        }

        return monto * PORCENTAJE_DESCUENTO;
    }

    @Override
    public String getDescripcion() {
        return "Cliente frecuente: " + getNombre()
                + " | DNI: " + getDni()
                + " | Correo: " + getCorreo()
                + " | Descuento: 10%";
    }
}
