
package pe.edu.isil.repositorio;

import java.util.List;
import pe.edu.isil.modelo.Cliente;

public interface RepositorioClientes {

    void guardar(Cliente cliente);

    Cliente buscarPorDni(String dni);

    List<Cliente> listar();

    boolean eliminar(String dni);
}
