package pe.edu.isil.repositorio;

import java.util.List;
import pe.edu.isil.modelo.Producto;

/**
 * Contrato de almacenamiento. El integrante 4 puede implementarlo con JDBC/JPA
 * sin cambiar el servicio ni el menú.
 */
public interface RepositorioProductos {
    /** Inserta el producto o lo actualiza si el código ya existe. */
    void guardar(Producto producto);

    /** Devuelve null si no existe. */
    Producto buscarPorCodigo(String codigo);

    List<Producto> listar();

    boolean eliminar(String codigo);
}
