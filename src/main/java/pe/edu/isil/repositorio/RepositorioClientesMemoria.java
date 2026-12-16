
package pe.edu.isil.repositorio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import pe.edu.isil.modelo.Cliente;

public class RepositorioClientesMemoria implements RepositorioClientes {

    private final Map<String, Cliente> clientes = new LinkedHashMap<>();

    @Override
    public void guardar(Cliente cliente) {
        clientes.put(cliente.getDni(), cliente);
    }

    @Override
    public Cliente buscarPorDni(String dni) {
        if (dni == null) {
            return null;
        }
        return clientes.get(dni.trim());
    }

    @Override
    public List<Cliente> listar() {
        return new ArrayList<>(clientes.values());
    }

    @Override
    public boolean eliminar(String dni) {
        if (dni == null) {
            return false;
        }
        return clientes.remove(dni.trim()) != null;
    }
}
