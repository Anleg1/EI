# Sistema de Gestión de Productos, Clientes y Ventas

## 1. Descripción del proyecto
El presente proyecto consiste en desarrollar un sistema de gestión de productos, clientes y ventas utilizando el lenguaje de programación Java. El sistema permite administrar el inventario de productos , la cartera de clientes y el registro de ventas con cálculo automático de IGV, descuentos por tipo de cliente y por próximo vencimiento, emisión de boletas y resumen estadístico.

El proyecto se desarrolla como parte de la **Evaluación Integral Final** del curso **Programación Orientada a Objetos**, integrando los conocimientos adquiridos durante el ciclo: encapsulamiento, herencia, clases abstractas, interfaces, polimorfismo, composición, colecciones, validaciones y manejo de excepciones.

## 2. Objetivo del proyecto
Desarrollar una aplicación integral en Java por consola que permita gestionar productos, clientes y ventas almacenados temporalmente en memoria, aplicando una arquitectura en capas y los principios de la Programación Orientada a Objetos.

**Objetivos específicos:**
* Modelar entidades con encapsulamiento, validaciones y relaciones de herencia y composición.
* Aplicar clases abstractas, interfaces y polimorfismo para resolver reglas de negocio .
* Almacenar, buscar, recorrer, ordenar y eliminar información mediante colecciones.
* Integrar los módulos de productos, clientes y ventas en una interfaz de consola unificada.
* Desacoplar la lógica de negocio del almacenamiento mediante interfaces de repositorio.

## 3. Tecnologías utilizadas
Para el desarrollo del proyecto se utilizaron las siguientes herramientas:
* **Lenguaje de programación:** Java.
* **Versión del JDK:** 21.
* **Entorno de desarrollo:** IntelliJ IDEA.
* **Gestión del proyecto:** Maven.
* **Control de versiones:** Git y GitHub.

## 4. Estructura del proyecto
El proyecto se encuentra organizado por capas dentro del paquete `pe.edu.isil`:

```text
EvaluacionFinal/
│
├── src/
│   └── main/
│       └── java/
│           └── pe/
│               └── edu/
│                   └── isil/
│                       ├── modelo/
│                       │   ├── Persona.java
│                       │   ├── Cliente.java
│                       │   ├── ClienteFrecuente.java
│                       │   ├── Producto.java
│                       │   ├── ProductoElectronico.java
│                       │   ├── ProductoPerecible.java
│                       │   ├── DetalleVenta.java
│                       │   └── Venta.java
│                       ├── repositorio/
│                       │   ├── RepositorioClientes.java
│                       │   ├── RepositorioClientesMemoria.java
│                       │   ├── RepositorioProductos.java
│                       │   ├── RepositorioProductosMemoria.java
│                       │   ├── RepositorioVentas.java
│                       │   └── RepositorioVentasMemoria.java
│                       ├── servicio/
│                       │   ├── ServicioClientes.java
│                       │   ├── ServicioProductos.java
│                       │   └── ServicioVentas.java
│                       ├── ui/
│                       │   ├── MenuClientes.java
│                       │   ├── MenuProductos.java
│                       │   └── MenuVentas.java
│                       ├── Main.java
│                       ├── MainClientes.java
│                       ├── MainProductos.java
│                       └── MainVentas.java
│
├── .gitignore
├── pom.xml
└── README.md
```

## 5. Descripción de las clases

### Paquete `modelo`
* **`Persona.java`:** Clase abstracta base que define `dni` (8 dígitos) y `nombre` (mínimo 3 caracteres) con validaciones.
* **`Cliente.java`:** Hereda de `Persona`, agrega `correo` validado y define `calcularDescuento(double monto)` devolviendo `0.0`.
* **`ClienteFrecuente.java`:** Hereda de `Cliente` y sobrescribe `calcularDescuento(double monto)` para aplicar un 10 % de descuento.
* **`Producto.java`:** Clase abstracta base con `codigo` (`P001`), `nombre`, `precio` base sin IGV, `stock` y la constante `IGV = 0.18`.
* **`ProductoElectronico.java`:** Subclase de `Producto` que agrega `mesesGarantia`.
* **`ProductoPerecible.java`:** Subclase de `Producto` con `fechaVencimiento`; verifica si está vencido y aplica 20 % de descuento si vence en 7 días o menos.
* **`DetalleVenta.java`:** Representa una línea de venta (producto, cantidad y precio unitario histórico al momento de la venta).
* **`Venta.java`:** Agrupa los detalles mediante composición y calcula subtotal, descuento, total, base imponible e IGV.

### Paquete `repositorio`
* **`RepositorioClientes.java` / `RepositorioProductos.java` / `RepositorioVentas.java`:** Interfaces que definen el contrato de almacenamiento (`guardar`, `buscar`, `listar`, `eliminar`).
* **`RepositorioClientesMemoria.java` / `RepositorioProductosMemoria.java` / `RepositorioVentasMemoria.java`:** Implementaciones temporales en memoria usando `LinkedHashMap`.

### Paquete `servicio`
* **`ServicioClientes.java`:** Gestiona registro, búsqueda por DNI o nombre y eliminación de clientes.
* **`ServicioProductos.java`:** Gestiona registro, búsqueda, ordenamiento por nombre/precio, actualización de precio/stock, validación de vencimiento y cálculo del valor del inventario.
* **`ServicioVentas.java`:** Controla el flujo del carrito, valida stock/vencimiento antes de confirmar, descuenta stock y calcula estadísticas de ventas.

### Paquete `ui` y clases `Main`
* **`MenuClientes.java` / `MenuProductos.java` / `MenuVentas.java`:** Menús interactivos de consola para cada módulo con captura y manejo de errores.
* **`Main.java`:** Punto de entrada integrado del sistema. Conecta los repositorios, servicios y menús, carga los datos iniciales de prueba y muestra el menú principal.
* **`MainClientes.java` / `MainProductos.java` / `MainVentas.java`:** Clases de prueba individual de cada módulo.

## 6. Funcionalidades implementadas

| Funcionalidad | Descripción |
| --- | --- |
| Gestión de productos | Registro (perecibles y electrónicos), listado ordenado por nombre o precio, búsqueda por nombre, actualización de precio/stock, eliminación y cálculo del valor del inventario. |
| Gestión de clientes | Registro (regulares y frecuentes), listado con cálculo de descuento, búsqueda por DNI o nombre y eliminación. |
| Registro de ventas | Carrito interactivo para agregar/quitar productos, validación de stock y productos vencidos, confirmación y emisión de boleta (`V0001`). |
| Cálculos automáticos | Cálculo de IGV (18 %), descuento del 20 % en perecibles próximos a vencer y descuento del 10 % para clientes frecuentes. |
| Consultas y resumen | Historial de ventas, consulta por número de boleta o DNI, ordenamiento de mayor a menor y resumen con total vendido, promedio, venta mayor y unidades por producto. |

## 7. Datos utilizados para las pruebas
Al iniciar `Main.java`, el sistema precarga los siguientes registros en memoria:

### Productos
| Código | Producto | Tipo | Precio sin IGV | Stock | Detalle |
| --- | --- | --- | --- | --- | --- |
| P001 | Teclado mecánico | Electrónico | 120.00 | 12 | Garantía: 18 meses |
| P002 | Webcam Full HD | Electrónico | 95.00 | 8 | Garantía: 12 meses |
| P003 | Café molido 250g | Perecible | 18.50 | 25 | Vence en 60 días |
| P004 | Queso fresco 500g | Perecible | 14.00 | 10 | Vence en 4 días (20 % desc.) |
| P005 | Jugo de naranja 1L | Perecible | 6.80 | 6 | Vencido hace 1 día |

### Clientes
| DNI | Nombre | Correo | Tipo | Descuento |
| --- | --- | --- | --- | --- |
| 45891234 | Valeria Mendoza | valeria.mendoza@correo.com | Regular | 0 % |
| 72345619 | Diego Salazar | diego.salazar@correo.com | Frecuente | 10 % |
| 70918273 | Camila Vargas | camila.vargas@correo.com | Frecuente | 10 % |

## 8. Instrucciones de ejecución
Para ejecutar el proyecto es necesario contar con **Java JDK 21** e **IntelliJ IDEA**.

**Procedimiento:**
1. Descargar o clonar el repositorio de GitHub:
   ```bash
   git clone https://github.com/Anleg1/EI.git
   ```
2. Abrir **IntelliJ IDEA** y seleccionar la opción **Open**.
3. Seleccionar la carpeta del proyecto.
4. Esperar a que IntelliJ IDEA cargue la configuración del proyecto Maven.
5. Ubicar el archivo `Main.java` dentro del paquete `pe.edu.isil`.
6. Ejecutar el archivo seleccionando la opción **Run 'Main.main()'**.
7. Navegar por el menú principal en la consola para probar los módulos de Productos, Clientes y Ventas.

## 9. Justificación del diseño y las colecciones
* **Arquitectura por capas e interfaces:** Separar el proyecto en `modelo`, `repositorio`, `servicio` y `ui` permite que la lógica de negocio dependa de interfaces (`Repositorio*`) y no de una implementación fija. Así, es posible cambiar el almacenamiento en memoria por una base de datos real (JDBC/JPA) sin modificar los servicios ni los menús.
* **Uso de `LinkedHashMap` y `ArrayList`:** Se utilizó `LinkedHashMap` en los repositorios en memoria para garantizar búsquedas rápidas por clave única (`codigo`, `dni`, `numero`) manteniendo el orden de inserción, y `ArrayList` en las listas de detalles de venta y ordenamientos con `Comparator`.
* **Polimorfismo:** `Venta` llama a `cliente.calcularDescuento(...)` y `DetalleVenta` llama a `producto.calcularPrecioVenta(...)` sin depender de condicionales `if/else` por tipo de subclase, lo que facilita agregar nuevas categorías o tipos de cliente en el futuro.

## 10. Integrantes del equipo
* Jorge Jerson Benito Mayhua 
* Franco Andrés Diaz Carreal 
* David Jared Damazo Valdeos 
* Miguel Angel Caycho Roque

## 11. Video de exposición
En el siguiente enlace se encuentra el video de exposición grupal, donde se presenta el desarrollo del proyecto, las funcionalidades implementadas y las decisiones tomadas durante su elaboración:

* **Enlace del video:** https://youtu.be/mXhDPVprZ78?si=yWzSocusqTyrrutS

## 12. Repositorio
* **GitHub:** https://github.com/Anleg1/EI.git

---
**Curso:** Programación Orientada a Objetos  
**Evaluación:** Evaluación Integral Final  
**Institución:** ISIL  
**Proyecto:** Sistema de Gestión de Productos, Clientes y Ventas
