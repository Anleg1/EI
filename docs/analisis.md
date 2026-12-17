# Análisis del sistema

## Problema
Una tienda que lleva sus productos, clientes y ventas en cuadernos u hojas sueltas pierde el control del stock, comete errores de cálculo y demora en encontrar información.

## Objetivo
Desarrollar una aplicación Java que registre productos y clientes, procese ventas, actualice el stock y conserve los datos en una base de datos.

## Actores
- **Vendedor:** registra clientes y ventas, consulta productos.
- **Administrador:** gestiona productos, precios y stock.

## Requerimientos funcionales
| Código | Requerimiento | Módulo |
|---|---|---|
| RF01 | Registrar, listar, buscar y eliminar productos | Productos |
| RF02 | Actualizar precio y stock | Productos |
| RF03 | Calcular el valor del inventario | Productos |
| RF04 | Registrar y buscar clientes | Clientes |
| RF05 | Registrar ventas y calcular totales | Ventas |
| RF06 | Guardar la información en base de datos | Persistencia |

## Requerimientos no funcionales
- Interfaz sencilla, con mensajes de error claros.
- Código organizado en paquetes (modelo, repositorio, servicio, ui).

## Reglas de negocio
1. El código de producto tiene el formato `P001` y no se repite.
2. El nombre tiene al menos 3 caracteres; el precio es mayor que 0; el stock no es negativo.
3. El precio de venta incluye IGV (18 %).
4. Un perecible que vence en 7 días o menos tiene 20 % de descuento.
5. No se vende un producto vencido ni más unidades que el stock.
6. Una venta debe tener al menos un producto; el stock se descuenta solo al confirmarla.
7. El precio unitario se fija al agregar el producto a la venta; el total resta el descuento del cliente y se desglosa en operación gravada e IGV.

## Clases principales y justificación
- `Producto` es abstracta porque todo producto real es de un tipo concreto.
- `ProductoPerecible` y `ProductoElectronico` heredan sus datos comunes (**herencia**).
- Los atributos son privados y se validan en los setters (**encapsulamiento**).
- `calcularPrecioVenta()` se comporta distinto en los perecibles (**polimorfismo**).
- `RepositorioProductos` es una interfaz: permite cambiar la memoria por JDBC/JPA sin tocar las reglas.
- `ServicioProductos` concentra las reglas y usa colecciones (`List`, `Map`).
- `Venta` se compone de `DetalleVenta` (**composición**) y delega el descuento en `Cliente.calcularDescuento()`: un `ClienteFrecuente` responde distinto (**polimorfismo**).
- `ServicioVentas` valida todas las líneas antes de descontar stock y calcula el resumen (total, promedio, venta mayor, unidades por producto con `Map`).

## Diagrama UML
![Diagrama de clases](uml.png)

Las cajas con línea continua ya están programadas. Las punteadas son la propuesta para clientes y deben ajustarse a lo que implementó el integrante 2.
