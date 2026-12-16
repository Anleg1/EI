
package pe.edu.isil.modelo;

public class Cliente extends Persona {

    private String correo;

    public Cliente(String dni, String nombre, String correo) {
        super(dni, nombre);
        setCorreo(correo);
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null ||
                !correo.trim().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException(
                    "El correo electrónico no es válido."
            );
        }
        this.correo = correo.trim();
    }

    public double calcularDescuento(double monto) {
        if (monto < 0) {
            throw new IllegalArgumentException(
                    "El monto no puede ser negativo."
            );
        }
        return 0.0;
    }

    @Override
    public String getDescripcion() {
        return "Cliente: " + getNombre()
                + " | DNI: " + getDni()
                + " | Correo: " + correo;
    }
}
