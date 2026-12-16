package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.ProductoPerecible;
import pe.edu.isil.repositorio.RepositorioProductos;

/** Reglas de negocio de productos. */
public class ServicioProductos {
    private final RepositorioProductos repositorio;

    public ServicioProductos(RepositorioProductos repositorio) {
        this.repositorio = repositorio;
    }

    public void registrar(Producto producto) {
        if (repositorio.buscarPorCodigo(producto.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe el código " + producto.getCodigo());
        }
        repositorio.guardar(producto);
    }

    public Producto obtener(String codigo) {
        Producto producto = repositorio.buscarPorCodigo(codigo);
        if (producto == null) {
            throw new IllegalArgumentException("No existe el producto " + codigo);
        }
        return producto;
    }

    public List<Producto> buscarPorNombre(String texto) {
        String buscado = texto.trim().toLowerCase();
        List<Producto> encontrados = new ArrayList<>();
        for (Producto p : repositorio.listar()) {
            if (p.getNombre().toLowerCase().contains(buscado)) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    public List<Producto> listarPorNombre() {
        List<Producto> lista = repositorio.listar();
        lista.sort(Comparator.comparing(Producto::getNombre, String.CASE_INSENSITIVE_ORDER));
        return lista;
    }

    public List<Producto> listarPorPrecio() {
        List<Producto> lista = repositorio.listar();
        lista.sort(Comparator.comparingDouble(Producto::calcularPrecioVenta));
        return lista;
    }

    public void actualizarPrecio(String codigo, double nuevoPrecio) {
        Producto p = obtener(codigo);
        p.setPrecio(nuevoPrecio);
        repositorio.guardar(p);
    }

    public void aumentarStock(String codigo, int cantidad) {
        validarCantidad(cantidad);
        Producto p = obtener(codigo);
        p.setStock(Math.addExact(p.getStock(), cantidad));
        repositorio.guardar(p);
    }

    /** Lo usará el módulo de ventas. */
    public void descontarStock(String codigo, int cantidad) {
        validarCantidad(cantidad);
        Producto p = obtener(codigo);
        if (p instanceof ProductoPerecible && ((ProductoPerecible) p).estaVencido()) {
            throw new IllegalArgumentException("No se puede vender un producto vencido.");
        }
        if (cantidad > p.getStock()) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + p.getStock());
        }
        p.setStock(p.getStock() - cantidad);
        repositorio.guardar(p);
    }

    public void eliminar(String codigo) {
        if (!repositorio.eliminar(codigo)) {
            throw new IllegalArgumentException("No existe el producto " + codigo);
        }
    }

    public double calcularValorInventario() {
        double total = 0;
        for (Producto p : repositorio.listar()) {
            total += p.getPrecio() * p.getStock();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    private void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }
    }
}
