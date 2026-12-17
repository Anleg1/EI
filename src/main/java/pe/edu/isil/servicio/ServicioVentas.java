package pe.edu.isil.servicio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.DetalleVenta;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.ProductoPerecible;
import pe.edu.isil.modelo.Venta;
import pe.edu.isil.repositorio.RepositorioVentas;

/**
 * Reglas de negocio de ventas. Usa los servicios de productos y clientes
 * para validar stock, vencimiento y cliente antes de registrar la venta.
 */
public class ServicioVentas {
    private final RepositorioVentas repositorio;
    private final ServicioProductos productos;
    private final ServicioClientes clientes;

    public ServicioVentas(RepositorioVentas repositorio, ServicioProductos productos,
                          ServicioClientes clientes) {
        this.repositorio = repositorio;
        this.productos = productos;
        this.clientes = clientes;
    }

    // ---------- Registro de una venta ----------

    /** Crea una venta vacía (aún no guardada) para el cliente indicado. */
    public Venta iniciarVenta(String dni) {
        Cliente cliente = clientes.obtener(dni);
        return new Venta(siguienteNumero(), LocalDate.now(), cliente);
    }

    /** Agrega un producto validando vencimiento y stock (incluye lo que ya está en la venta). */
    public void agregarProducto(Venta venta, String codigo, int cantidad) {
        validarCantidad(cantidad);
        Producto producto = productos.obtener(codigo);
        int totalPedido = Math.addExact(venta.getCantidadDe(producto.getCodigo()), cantidad);
        validarDisponible(producto, totalPedido);
        venta.agregarDetalle(producto, cantidad);
    }

    public void quitarProducto(Venta venta, String codigo) {
        if (!venta.quitarDetalle(codigo)) {
            throw new IllegalArgumentException("El producto " + codigo + " no está en la venta.");
        }
    }

    /**
     * Registra la venta: primero valida todas las líneas y recién después
     * descuenta el stock, para no dejar una venta a medias si una línea falla.
     */
    public void confirmar(Venta venta) {
        if (venta.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("La venta no tiene productos.");
        }
        if (repositorio.buscarPorNumero(venta.getNumero()) != null) {
            throw new IllegalArgumentException("La venta " + venta.getNumeroFormateado()
                    + " ya fue registrada.");
        }
        for (DetalleVenta d : venta.getDetalles()) {
            validarDisponible(productos.obtener(d.getProducto().getCodigo()), d.getCantidad());
        }
        for (DetalleVenta d : venta.getDetalles()) {
            productos.descontarStock(d.getProducto().getCodigo(), d.getCantidad());
        }
        repositorio.guardar(venta);
    }

    // ---------- Consultas ----------

    public List<Venta> listar() {
        return repositorio.listar();
    }

    /** Acepta el número como "V0001" o como "1". */
    public Venta obtener(String numeroTexto) {
        if (numeroTexto == null || numeroTexto.isBlank()) {
            throw new IllegalArgumentException("Ingrese el número de venta.");
        }
        String limpio = numeroTexto.trim().toUpperCase();
        if (limpio.startsWith("V")) {
            limpio = limpio.substring(1);
        }
        if (!limpio.matches("\\d{1,9}")) {
            throw new IllegalArgumentException("Número de venta no válido: " + numeroTexto);
        }
        Venta venta = repositorio.buscarPorNumero(Integer.parseInt(limpio));
        if (venta == null) {
            throw new IllegalArgumentException("No existe la venta " + numeroTexto.trim());
        }
        return venta;
    }

    public List<Venta> listarPorCliente(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos.");
        }
        List<Venta> encontradas = new ArrayList<>();
        for (Venta v : repositorio.listar()) {
            if (v.getCliente().getDni().equals(dni.trim())) {
                encontradas.add(v);
            }
        }
        return encontradas;
    }

    /** De la venta más alta a la más baja. */
    public List<Venta> listarPorTotal() {
        List<Venta> lista = repositorio.listar();
        lista.sort(Comparator.comparingDouble(Venta::calcularTotal).reversed());
        return lista;
    }

    // ---------- Cálculos / resumen ----------

    public double calcularTotalVendido() {
        double total = 0;
        for (Venta v : repositorio.listar()) {
            total += v.calcularTotal();
        }
        return redondear(total);
    }

    public double calcularTotalDescuentos() {
        double total = 0;
        for (Venta v : repositorio.listar()) {
            total += v.calcularDescuento();
        }
        return redondear(total);
    }

    public double calcularPromedioVenta() {
        int cantidad = repositorio.listar().size();
        return cantidad == 0 ? 0 : redondear(calcularTotalVendido() / cantidad);
    }

    public double calcularVentaMayor() {
        double mayor = 0;
        for (Venta v : repositorio.listar()) {
            mayor = Math.max(mayor, v.calcularTotal());
        }
        return mayor;
    }

    /** Unidades vendidas por producto, ordenadas de mayor a menor. */
    public Map<String, Integer> calcularUnidadesPorProducto() {
        Map<String, Integer> unidades = new LinkedHashMap<>();
        for (Venta v : repositorio.listar()) {
            for (DetalleVenta d : v.getDetalles()) {
                String clave = d.getProducto().getCodigo() + " - " + d.getProducto().getNombre();
                unidades.merge(clave, d.getCantidad(), Integer::sum);
            }
        }
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(unidades.entrySet());
        entradas.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

        Map<String, Integer> ordenado = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : entradas) {
            ordenado.put(e.getKey(), e.getValue());
        }
        return ordenado;
    }

    // ---------- Apoyo ----------

    private int siguienteNumero() {
        int mayor = 0;
        for (Venta v : repositorio.listar()) {
            mayor = Math.max(mayor, v.getNumero());
        }
        return mayor + 1;
    }

    private void validarDisponible(Producto producto, int cantidad) {
        if (producto instanceof ProductoPerecible perecible && perecible.estaVencido()) {
            throw new IllegalArgumentException("No se puede vender " + producto.getNombre()
                    + ": está vencido.");
        }
        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException("Stock insuficiente de " + producto.getNombre()
                    + ". Disponible: " + producto.getStock());
        }
    }

    private void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
