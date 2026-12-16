
package pe.edu.isil.modelo;

public abstract class Persona {

    private String dni;
    private String nombre;

    public Persona(String dni, String nombre) {
        setDni(dni);
        setNombre(nombre);
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException(
                    "El DNI debe tener exactamente 8 dígitos."
            );
        }
        this.dni = dni.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3) {
            throw new IllegalArgumentException(
                    "El nombre debe tener al menos 3 caracteres."
            );
        }
        this.nombre = nombre.trim();
    }

    public abstract String getDescripcion();
}
