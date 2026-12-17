package pe.edu.isil.repositorio;

import java.util.List;
import pe.edu.isil.modelo.Venta;

/**
 * Contrato de almacenamiento de ventas. El integrante 4 puede implementarlo
 * con JDBC/JPA sin cambiar el servicio ni el menú.
 */
public interface RepositorioVentas {
    /** Guarda la venta con todos sus detalles. */
    void guardar(Venta venta);

    /** Devuelve null si no existe. */
    Venta buscarPorNumero(int numero);

    List<Venta> listar();
}
