package pe.edu.isil.repositorio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pe.edu.isil.modelo.Producto;

/** Implementación temporal en memoria: los datos se pierden al cerrar. */
public class RepositorioProductosMemoria implements RepositorioProductos {
    private final Map<String, Producto> productos = new LinkedHashMap<>();

    @Override
    public void guardar(Producto producto) {
        productos.put(producto.getCodigo(), producto);
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo.trim().toUpperCase());
    }

    @Override
    public List<Producto> listar() {
        return new ArrayList<>(productos.values());
    }

    @Override
    public boolean eliminar(String codigo) {
        return productos.remove(codigo.trim().toUpperCase()) != null;
    }
}
