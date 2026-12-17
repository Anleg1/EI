# Sistema de Gestión de Productos, Clientes y Ventas

## 1. Descripción del proyecto
El presente proyecto consiste en desarrollar un sistema de gestión de productos, clientes y ventas utilizando el lenguaje de programación Java. El sistema permite administrar el inventario de productos (electrónicos y perecibles), la cartera de clientes (regulares y frecuentes) y el registro de ventas con cálculo automático de IGV, descuentos por tipo de cliente y por próximo vencimiento, emisión de boletas y resumen estadístico.

El proyecto se desarrolla como parte de la **Evaluación Integral Final** del curso **Programación Orientada a Objetos**, integrando los conocimientos adquiridos durante el ciclo: encapsulamiento, herencia, clases abstractas, interfaces, polimorfismo, composición, colecciones, validaciones y manejo de excepciones.

## 2. Objetivo del proyecto
Desarrollar una aplicación integral en Java por consola que permita gestionar productos, clientes y ventas almacenados temporalmente en memoria, aplicando una arquitectura en capas y los principios de la Programación Orientada a Objetos.

**Objetivos específicos:**
* Modelar entidades con encapsulamiento, validaciones y relaciones de herencia y composición.
* Aplicar clases abstractas, interfaces y polimorfismo para resolver reglas de negocio (descuentos e IGV).
* Almacenar, buscar, recorrer, ordenar y eliminar información mediante colecciones (`LinkedHashMap` y `ArrayList`).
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
| Gestión de clientes | Registro (regulares y frecuentes), listado con cálculo de descuento, búsqueda por DNI o nombre y
