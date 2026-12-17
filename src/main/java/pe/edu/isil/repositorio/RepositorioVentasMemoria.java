package pe.edu.isil.repositorio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pe.edu.isil.modelo.Venta;

/** Implementación temporal en memoria: los datos se pierden al cerrar. */
public class RepositorioVentasMemoria implements RepositorioVentas {
    private final Map<Integer, Venta> ventas = new LinkedHashMap<>();

    @Override
    public void guardar(Venta venta) {
        ventas.put(venta.getNumero(), venta);
    }

    @Override
    public Venta buscarPorNumero(int numero) {
        return ventas.get(numero);
    }

    @Override
    public List<Venta> listar() {
        return new ArrayList<>(ventas.values());
    }
}
