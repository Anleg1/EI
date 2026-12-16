
package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.List;

import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.repositorio.RepositorioClientes;

public class ServicioClientes {

    private final RepositorioClientes repositorio;

    public ServicioClientes(RepositorioClientes repositorio) {
        this.repositorio = repositorio;
    }

    public void registrar(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "El cliente no puede ser nulo."
            );
        }

        if (repositorio.buscarPorDni(cliente.getDni()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un cliente con DNI " + cliente.getDni()
            );
        }

        repositorio.guardar(cliente);
    }

    public Cliente obtener(String dni) {
        Cliente cliente = repositorio.buscarPorDni(dni);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "No existe un cliente con DNI " + dni
            );
        }

        return cliente;
    }

    public List<Cliente> listar() {
        return repositorio.listar();
    }

    public List<Cliente> buscarPorNombre(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Ingrese un nombre para buscar."
            );
        }

        String buscado = texto.trim().toLowerCase();
        List<Cliente> encontrados = new ArrayList<>();

        for (Cliente cliente : repositorio.listar()) {
            if (cliente.getNombre().toLowerCase().contains(buscado)) {
                encontrados.add(cliente);
            }
        }

        return encontrados;
    }

    public void eliminar(String dni) {
        if (!repositorio.eliminar(dni)) {
            throw new IllegalArgumentException(
                    "No existe el cliente con DNI " + dni
            );
        }
    }
}
