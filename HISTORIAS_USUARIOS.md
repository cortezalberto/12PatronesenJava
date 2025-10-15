1# Historias de Usuario - Sistema de Comercio Electrónico

## Información del Proyecto

**Proyecto:** Sistema de Comercio Electrónico con Patrones de Diseño
**Versión:** 2.0
**Fecha:** Octubre 2025
**Equipo:** Desarrollo Los Cortez
**Arquitectura:** Estructura organizada por paquetes con 8 patrones de diseño

---

## Estructura del Proyecto

El proyecto está organizado en paquetes que reflejan las categorías de patrones de diseño:

```
src/
├── Main.java (Clase principal de demostración)
└── patrones/
    ├── creacional/
    │   ├── singleton/    → DatabaseConnection
    │   ├── factory/      → Producto, Libro, Electronico, ProductoFactory
    │   └── builder/      → Pedido (con PedidoBuilder interno)
    ├── estructural/
    │   ├── decorator/    → ProductoDecorador + 3 decoradores concretos
    │   └── adapter/      → ServicioEnvio + 3 sistemas + 3 adaptadores
    └── comportamiento/
        ├── observer/     → Observer, Cliente, Tienda
        ├── strategy/     → EstrategiaPago + 3 estrategias + CarritoCompra
        └── chain/        → ValidadorPedido + 4 validadores concretos
```

**Compilación:**
```bash
# Windows
javac -d out -encoding UTF-8 src\Main.java src\patrones\**\*.java
java -cp out Main

# Linux/Mac
javac -d out -encoding UTF-8 src/Main.java src/patrones/**/*.java
java -cp out Main
```

---

## Épica 1: Gestión de Conexión a Base de Datos

### HU-001: Conexión Única a Base de Datos (Patrón Singleton)

**Como** administrador del sistema
**Quiero** que exista una única instancia de conexión a la base de datos
**Para** optimizar recursos y evitar múltiples conexiones innecesarias

**Criterios de Aceptación:**
- ✓ Solo puede existir una instancia de DatabaseConnection en todo el sistema
- ✓ Todas las solicitudes de conexión retornan la misma instancia
- ✓ La conexión se crea de forma lazy (solo cuando se solicita por primera vez)
- ✓ El constructor es privado para evitar instanciación externa
- ✓ El método getInstance() es thread-safe

**Prioridad:** Alta
**Estimación:** 3 puntos
**Dependencias:** Ninguna

**Notas Técnicas:**
- Implementar patrón Singleton clásico
- Clase: `patrones.creacional.singleton.DatabaseConnection`
- Connection string: jdbc:mysql://localhost:3306/midb
- Import requerido en Main: `import patrones.creacional.singleton.DatabaseConnection;`

**Casos de Prueba:**
1. Verificar que db1.getInstance() == db2.getInstance() retorna true
2. Intentar crear instancia con new debe fallar (constructor privado)
3. Ejecutar queries básicas a través de la instancia única

---

## Épica 2: Catálogo de Productos

### HU-002: Creación de Productos mediante Factory (Patrón Factory)

**Como** administrador de tienda
**Quiero** crear diferentes tipos de productos de forma estandarizada
**Para** mantener consistencia en la creación de objetos del catálogo

**Criterios de Aceptación:**
- ✓ ProductoFactory puede crear Libros con nombre, precio y autor
- ✓ ProductoFactory puede crear Electrónicos con nombre, precio y garantía
- ✓ Método genérico crearProducto() acepta tipo como string
- ✓ Métodos específicos crearLibro() y crearElectronico() con parámetros personalizados
- ✓ Se lanza IllegalArgumentException para tipos no válidos
- ✓ Todos los productos heredan de clase abstracta Producto

**Prioridad:** Alta
**Estimación:** 5 puntos
**Dependencias:** Ninguna

**Notas Técnicas:**
- Paquete: `patrones.creacional.factory`
- Clase abstracta `Producto` con método abstracto mostrarInfo()
- Subclases: `Libro`, `Electronico`
- Factory: `ProductoFactory` utiliza métodos estáticos
- Imports requeridos en Main:
  ```java
  import patrones.creacional.factory.Producto;
  import patrones.creacional.factory.ProductoFactory;
  ```

**Casos de Prueba:**
1. Crear libro con autor "Gabriel García Márquez" y verificar atributos
2. Crear electrónico con garantía de 24 meses
3. Intentar crear producto tipo "ropa" debe lanzar excepción
4. Verificar que libro instanceof Producto == true

---

### HU-003: Visualización de Información de Productos

**Como** usuario de la tienda
**Quiero** ver la información detallada de cada producto
**Para** tomar decisiones de compra informadas

**Criterios de Aceptación:**
- ✓ Los Libros muestran: nombre, autor y precio
- ✓ Los Electrónicos muestran: nombre, garantía en meses y precio
- ✓ El formato de salida es legible y consistente
- ✓ Los precios se muestran con símbolo $ y 2 decimales

**Prioridad:** Media
**Estimación:** 2 puntos
**Dependencias:** HU-002

**Casos de Prueba:**
1. Mostrar info de libro debe incluir "Autor:"
2. Mostrar info de electrónico debe incluir "Garantía: X meses"
3. Precio debe mostrarse como $XX.XX

---

## Épica 3: Sistema de Notificaciones

### HU-004: Suscripción de Clientes a Notificaciones (Patrón Observer)

**Como** cliente de la tienda
**Quiero** suscribirme a notificaciones de ofertas
**Para** estar informado de promociones y descuentos

**Criterios de Aceptación:**
- ✓ Los clientes pueden suscribirse a una tienda
- ✓ Los clientes pueden desuscribirse en cualquier momento
- ✓ Una tienda puede tener múltiples clientes suscritos
- ✓ Al suscribirse se confirma la acción con mensaje
- ✓ Al desuscribirse se confirma la acción con mensaje

**Prioridad:** Alta
**Estimación:** 5 puntos
**Dependencias:** Ninguna

**Notas Técnicas:**
- Paquete: `patrones.comportamiento.observer`
- Implementar patrón Observer con interfaz `Observer`
- `Tienda` actúa como Subject
- `Cliente` actúa como ConcreteObserver
- Usar ArrayList para mantener lista de observadores
- Imports requeridos en Main:
  ```java
  import patrones.comportamiento.observer.Cliente;
  import patrones.comportamiento.observer.Tienda;
  ```

**Casos de Prueba:**
1. Suscribir 3 clientes y verificar que la lista contiene 3 elementos
2. Desuscribir un cliente y verificar que la lista contiene 2 elementos
3. Verificar mensajes de confirmación en consola

---

### HU-005: Notificación de Ofertas a Clientes Suscritos

**Como** administrador de tienda
**Quiero** notificar ofertas a todos los clientes suscritos
**Para** aumentar las ventas mediante promociones dirigidas

**Criterios de Aceptación:**
- ✓ Al publicar una oferta, todos los clientes suscritos reciben notificación
- ✓ Los clientes no suscritos no reciben notificaciones
- ✓ El mensaje de oferta se personaliza con el nombre del cliente
- ✓ Se muestra el número total de clientes notificados
- ✓ Las notificaciones se envían de forma síncrona e inmediata

**Prioridad:** Alta
**Estimación:** 3 puntos
**Dependencias:** HU-004

**Casos de Prueba:**
1. Crear oferta "50% descuento" con 3 clientes suscritos
2. Verificar que cada cliente recibe el mensaje exacto
3. Desuscribir 1 cliente y verificar que solo 2 reciben siguiente oferta
4. Verificar output: "Notificando a X clientes"

---

## Épica 4: Proceso de Compra

### HU-006: Gestión del Carrito de Compras

**Como** cliente
**Quiero** agregar productos a mi carrito de compras
**Para** realizar una compra de múltiples artículos

**Criterios de Aceptación:**
- ✓ Puedo agregar cualquier tipo de producto al carrito
- ✓ El carrito confirma cada producto agregado con mensaje
- ✓ El carrito calcula el total sumando precios de todos los productos
- ✓ Puedo ver todos los productos en el carrito durante checkout
- ✓ El carrito valida que no esté vacío antes de checkout

**Prioridad:** Alta
**Estimación:** 5 puntos
**Dependencias:** HU-002

**Notas Técnicas:**
- Paquete: `patrones.comportamiento.strategy`
- Clase: `CarritoCompra`
- Usar ArrayList<Producto> para almacenar productos
- Método calcularTotal() itera y suma precios
- Imports requeridos en Main:
  ```java
  import patrones.comportamiento.strategy.CarritoCompra;
  import patrones.creacional.factory.Producto;
  ```

**Casos de Prueba:**
1. Agregar 2 productos y verificar total = suma de precios
2. Intentar checkout con carrito vacío debe mostrar error
3. Verificar que productos se listan correctamente

---

### HU-007: Selección de Método de Pago (Patrón Strategy)

**Como** cliente
**Quiero** seleccionar mi método de pago preferido
**Para** completar la compra de manera conveniente

**Criterios de Aceptación:**
- ✓ Puedo pagar con tarjeta de crédito/débito
- ✓ Puedo pagar en efectivo con 5% descuento
- ✓ Puedo pagar con PayPal usando mi email
- ✓ El método de pago se puede cambiar antes del checkout
- ✓ El sistema valida que haya un método de pago seleccionado

**Prioridad:** Alta
**Estimación:** 5 puntos
**Dependencias:** HU-006

**Notas Técnicas:**
- Paquete: `patrones.comportamiento.strategy`
- Implementar patrón Strategy con interfaz `EstrategiaPago`
- Tres estrategias concretas: `PagoTarjeta`, `PagoEfectivo`, `PagoPayPal`
- `CarritoCompra` es el Context que usa la estrategia
- Imports requeridos en Main:
  ```java
  import patrones.comportamiento.strategy.PagoTarjeta;
  import patrones.comportamiento.strategy.PagoEfectivo;
  import patrones.comportamiento.strategy.PagoPayPal;
  ```

**Casos de Prueba:**
1. Intentar checkout sin método de pago debe mostrar error
2. Cambiar de PagoTarjeta a PagoEfectivo debe funcionar
3. Verificar que cada estrategia procesa el pago correctamente

---

### HU-008: Procesamiento de Pago con Tarjeta

**Como** cliente
**Quiero** pagar con tarjeta de crédito/débito
**Para** realizar compras de forma segura y rápida

**Criterios de Aceptación:**
- ✓ Se solicita número de tarjeta
- ✓ Solo se muestran los últimos 4 dígitos por seguridad
- ✓ Se procesa el pago por el monto total exacto
- ✓ Se confirma el pago exitoso

**Prioridad:** Alta
**Estimación:** 3 puntos
**Dependencias:** HU-007

**Casos de Prueba:**
1. Pagar $100 con tarjeta "4532-1234-5678-9012"
2. Verificar output: "terminada en 9012"
3. Verificar monto exacto: $100.00

---

### HU-009: Procesamiento de Pago en Efectivo con Descuento

**Como** cliente
**Quiero** pagar en efectivo y recibir descuento
**Para** ahorrar dinero en mis compras

**Criterios de Aceptación:**
- ✓ Se aplica 5% de descuento automático al pagar en efectivo
- ✓ Se muestra el monto original
- ✓ Se muestra el monto final con descuento aplicado
- ✓ El cálculo del descuento es correcto (monto * 0.95)

**Prioridad:** Media
**Estimación:** 2 puntos
**Dependencias:** HU-007

**Casos de Prueba:**
1. Pagar $100 en efectivo debe resultar en $95
2. Verificar mensaje "Se aplicó 5% descuento"
3. Verificar "Total a pagar: $95.00"

---

### HU-010: Procesamiento de Pago con PayPal

**Como** cliente
**Quiero** pagar con mi cuenta PayPal
**Para** utilizar mi método de pago en línea preferido

**Criterios de Aceptación:**
- ✓ Se solicita email de cuenta PayPal
- ✓ Se procesa el pago por el monto total exacto
- ✓ Se muestra el email de la cuenta utilizada
- ✓ Se confirma el pago exitoso

**Prioridad:** Media
**Estimación:** 2 puntos
**Dependencias:** HU-007

**Casos de Prueba:**
1. Pagar con email "usuario@email.com"
2. Verificar output incluye el email
3. Verificar monto correcto

---

### HU-011: Proceso Completo de Checkout

**Como** cliente
**Quiero** completar el proceso de compra
**Para** finalizar mi orden y recibir mis productos

**Criterios de Aceptación:**
- ✓ Se muestra resumen de productos en el carrito
- ✓ Se muestra el total a pagar
- ✓ Se procesa el pago con el método seleccionado
- ✓ Se confirma que la compra fue completada exitosamente
- ✓ El formato de salida es profesional y claro

**Prioridad:** Alta
**Estimación:** 3 puntos
**Dependencias:** HU-006, HU-007

**Casos de Prueba:**
1. Checkout con 2 productos y pago con tarjeta
2. Verificar output incluye: "=== CHECKOUT ==="
3. Verificar listado de productos con mostrarInfo()
4. Verificar total calculado correctamente
5. Verificar "¡Compra completada!"

---

## Épica 5: Demostración del Sistema

### HU-012: Demostración Completa de Patrones de Diseño

**Como** usuario técnico/estudiante
**Quiero** ejecutar una demostración completa del sistema
**Para** ver todos los patrones de diseño en acción

**Criterios de Aceptación:**
- ✓ Main.java ejecuta ejemplos de los 4 patrones
- ✓ Cada patrón está claramente identificado en el output
- ✓ Los ejemplos son representativos y realistas
- ✓ El flujo es lógico y fácil de seguir
- ✓ Se incluyen múltiples casos de uso por patrón

**Prioridad:** Alta
**Estimación:** 8 puntos
**Dependencias:** Todas las HU anteriores

**Notas Técnicas:**
- Archivo principal: `src/Main.java`
- Requiere imports específicos de todos los paquetes (30+ imports)
- El Main debe compilarse con acceso a todos los paquetes en src/

**Demostración Incluye:**

1. **Singleton** (patrones.creacional.singleton):
   - Crear 2 referencias y verificar que son la misma instancia
   - Ejecutar query de ejemplo

2. **Factory** (patrones.creacional.factory):
   - Crear 2 libros con diferentes autores
   - Crear 2 electrónicos con diferentes garantías
   - Mostrar información de todos los productos

3. **Observer** (patrones.comportamiento.observer):
   - Crear tienda "TechStore"
   - Suscribir 3 clientes
   - Publicar oferta "50% descuento en laptops"
   - Desuscribir 1 cliente
   - Publicar oferta "Black Friday: 70% descuento"

4. **Strategy** (patrones.comportamiento.strategy):
   - Carrito 1: Libro + Laptop con pago tarjeta
   - Carrito 2: Teléfono + Libro con pago efectivo (descuento)
   - Carrito 3: Laptop + Teléfono con PayPal

5. **Decorator** (patrones.estructural.decorator):
   - Producto simple: iPad Pro
   - Producto con envoltura de regalo
   - Producto con múltiples decoradores: MacBook + Seguro + Garantía + Envoltura

6. **Builder** (patrones.creacional.builder):
   - Pedido simple: Productos + Dirección + Envío Standard
   - Pedido complejo: Productos + Express + Regalo + Mensaje + Notas

7. **Chain of Responsibility** (patrones.comportamiento.chain):
   - Validar Pedido 1 con cadena de validadores
   - Validar Pedido 2 con cadena de validadores

8. **Adapter** (patrones.estructural.adapter):
   - Envío con DHL (kg)
   - Envío con FedEx (lbs)
   - Envío con Correos (gramos)

**Casos de Prueba:**
1. Compilar todos los archivos desde src/ con javac
2. Ejecutar Main y verificar que los 8 patrones funcionan sin errores
3. Verificar output formateado correctamente con títulos por patrón
4. Verificar cálculos correctos en todos los escenarios
5. Confirmar que no hay errores de imports o package declarations

---

## Resumen de Prioridades

### Alta (10 historias)
- HU-001: Conexión única BD (Singleton)
- HU-002: Factory de productos
- HU-004: Suscripción clientes (Observer)
- HU-005: Notificación ofertas
- HU-006: Carrito de compras
- HU-007: Selección método pago (Strategy)
- HU-008: Pago con tarjeta
- HU-011: Checkout completo
- HU-012: Demostración completa

### Media (3 historias)
- HU-003: Visualización productos
- HU-009: Pago efectivo con descuento
- HU-010: Pago PayPal

---

## Estimación Total

**Total Puntos:** 46 puntos
**Sprint sugerido:** 2 sprints de 2 semanas

### Sprint 1 (23 puntos)
- Épica 1: Gestión de BD (3 pts)
- Épica 2: Catálogo de Productos (7 pts)
- Épica 3: Sistema de Notificaciones (8 pts)

### Sprint 2 (23 puntos)
- Épica 4: Proceso de Compra (15 pts)
- Épica 5: Demostración del Sistema (8 pts)

---

## Definición de Terminado (DoD)

- [ ] Código implementado según criterios de aceptación
- [ ] Código compilado sin errores ni warnings
- [ ] Patrón de diseño correctamente implementado
- [ ] Casos de prueba ejecutados manualmente con éxito
- [ ] Código comentado apropiadamente
- [ ] Output en consola es claro y profesional
- [ ] Integración con Main.java funcional
- [ ] Revisión de código completada

---

## Glosario

### Patrones de Diseño:
**Singleton:** Patrón creacional que garantiza una única instancia de una clase
**Factory:** Patrón creacional que encapsula la creación de objetos
**Builder:** Patrón creacional que construye objetos complejos paso a paso
**Decorator:** Patrón estructural que agrega funcionalidades dinámicamente
**Adapter:** Patrón estructural que adapta interfaces incompatibles
**Observer:** Patrón de comportamiento que define dependencia uno-a-muchos
**Strategy:** Patrón de comportamiento que define familia de algoritmos intercambiables
**Chain of Responsibility:** Patrón de comportamiento que pasa solicitudes a través de una cadena

### Términos Técnicos:
**Package:** Organización de clases en directorios con namespace (paquete)
**Import:** Declaración para usar clases de otros paquetes
**Subject:** Objeto observado en patrón Observer
**ConcreteObserver:** Implementación específica de observador
**Context:** Clase que utiliza una estrategia en patrón Strategy
**Target:** Interfaz esperada por el cliente en patrón Adapter
**Adaptee:** Sistema externo a adaptar en patrón Adapter
**Handler:** Manejador en cadena de responsabilidad
**Checkout:** Proceso final de compra

---

## Contacto

**Product Owner:** Los Cortez Development Team
**Scrum Master:** [A definir]
**Equipo de Desarrollo:** [A definir]

---

# ARQUITECTURA Y ORGANIZACIÓN DEL CÓDIGO

## Refactorización a Estructura de Paquetes

El proyecto ha sido completamente refactorizado para seguir una arquitectura organizada por patrones de diseño. Esta estructura facilita:

1. **Mantenibilidad**: Cada patrón está aislado en su propio paquete
2. **Escalabilidad**: Agregar nuevos patrones es straightforward
3. **Comprensión**: La estructura del código refleja los conceptos de diseño
4. **Educación**: Ideal para aprender patrones de diseño organizados

### Mapeo de Clases a Paquetes:

| Clase | Paquete | Categoría |
|-------|---------|-----------|
| DatabaseConnection | patrones.creacional.singleton | Creacional |
| Producto, Libro, Electronico, ProductoFactory | patrones.creacional.factory | Creacional |
| Pedido (con PedidoBuilder) | patrones.creacional.builder | Creacional |
| ProductoDecorador, EnvolturaRegaloDecorador, SeguroDecorador, GarantiaExtendidaDecorador | patrones.estructural.decorator | Estructural |
| ServicioEnvio, SistemaDHL, SistemaFedEx, SistemaCorreos, AdaptadorDHL, AdaptadorFedEx, AdaptadorCorreos | patrones.estructural.adapter | Estructural |
| Observer, Cliente, Tienda | patrones.comportamiento.observer | Comportamiento |
| EstrategiaPago, PagoTarjeta, PagoEfectivo, PagoPayPal, CarritoCompra | patrones.comportamiento.strategy | Comportamiento |
| ValidadorPedido, ValidadorStock, ValidadorDireccion, ValidadorMontoPedido, ValidadorMetodoPago | patrones.comportamiento.chain | Comportamiento |

### Dependencias entre Paquetes:

```
patrones.creacional.factory (Producto)
    ↓
    ├─→ patrones.creacional.builder (Pedido usa List<Producto>)
    ├─→ patrones.estructural.decorator (ProductoDecorador envuelve Producto)
    └─→ patrones.comportamiento.strategy (CarritoCompra usa List<Producto>)

patrones.creacional.builder (Pedido)
    ↓
    └─→ patrones.comportamiento.chain (ValidadorPedido valida Pedido)
```

### Consideraciones Importantes:

1. **Imports Específicos**: Usar imports específicos en lugar de wildcards (*)
   ```java
   // Correcto
   import patrones.creacional.factory.Producto;

   // Incorrecto (puede causar ambigüedad)
   import patrones.creacional.factory.*;
   ```

2. **Compilación**: Compilar desde el directorio raíz con classpath src/
   ```bash
   javac -cp src src/Main.java src/patrones/**/*.java
   ```

3. **Package Declarations**: Todas las clases excepto Main.java tienen declaración de paquete
   ```java
   package patrones.creacional.singleton;
   ```

---

*Documento actualizado: Octubre 2025*

---

# HISTORIAS DE USUARIO DETALLADAS

## Épica 6: Personalización de Productos

### HU-013: Agregar Funcionalidades Adicionales a Productos (Patrón Decorator)

**Como** cliente
**Quiero** agregar funcionalidades opcionales a los productos
**Para** personalizar mi compra según mis necesidades

**Criterios de Aceptación:**
- ✓ Puedo agregar envoltura de regalo a cualquier producto (+$3.50)
- ✓ Puedo agregar seguro contra daños (10% del precio del producto)
- ✓ Puedo agregar garantía extendida para electrónicos ($2.50 por mes adicional)
- ✓ Los decoradores son combinables (puedo agregar múltiples)
- ✓ El precio se calcula correctamente con todos los decoradores aplicados
- ✓ La información del producto muestra todos los extras agregados

**Prioridad:** Alta
**Estimación:** 8 puntos
**Dependencias:** HU-002

**Notas Técnicas:**
- Paquete: `patrones.estructural.decorator`
- Implementar patrón Decorator con `ProductoDecorador` como clase base abstracta
- Decoradores concretos: `EnvolturaRegaloDecorador`, `SeguroDecorador`, `GarantiaExtendidaDecorador`
- Cada decorador extiende ProductoDecorador y envuelve un Producto
- Los decoradores sobrescriben getPrecio() y mostrarInfo() para agregar funcionalidad
- Dependencia: requiere importar `patrones.creacional.factory.Producto`
- Imports requeridos en Main:
  ```java
  import patrones.estructural.decorator.EnvolturaRegaloDecorador;
  import patrones.estructural.decorator.SeguroDecorador;
  import patrones.estructural.decorator.GarantiaExtendidaDecorador;
  ```

**Casos de Prueba:**
1. Producto base: iPad Pro $799.99
2. iPad + Envoltura: $803.49
3. MacBook + Seguro + Garantía extendida + Envoltura: verificar cálculo correcto
4. Verificar que mostrarInfo() muestra todos los extras

---

## Épica 7: Gestión Avanzada de Pedidos

### HU-014: Construir Pedidos Complejos (Patrón Builder)

**Como** cliente
**Quiero** crear pedidos con múltiples opciones personalizables
**Para** especificar exactamente cómo quiero recibir mi compra

**Criterios de Aceptación:**
- ✓ Puedo especificar dirección de envío (obligatorio)
- ✓ Puedo elegir método de envío: Standard ($5) o Express ($15)
- ✓ Puedo marcar el pedido como regalo
- ✓ Si es regalo, puedo agregar mensaje personalizado
- ✓ Si es regalo, puedo solicitar envoltura de regalo (+$3.50)
- ✓ Puedo agregar notas especiales para el envío
- ✓ El pedido calcula automáticamente el total incluyendo costos de envío
- ✓ El resumen del pedido muestra toda la información configurada

**Prioridad:** Alta
**Estimación:** 8 puntos
**Dependencias:** HU-002

**Notas Técnicas:**
- Paquete: `patrones.creacional.builder`
- Implementar patrón Builder con clase interna `PedidoBuilder`
- Constructor privado en Pedido - solo el Builder puede crear instancias
- Métodos fluent interface: conMetodoEnvio(), esRegalo(), conMensajeRegalo(), etc.
- Método construir() retorna el Pedido completo
- Dependencia: requiere importar `patrones.creacional.factory.Producto`
- Imports requeridos en Main:
  ```java
  import patrones.creacional.builder.Pedido;
  import java.util.ArrayList;
  import java.util.List;
  ```

**Casos de Prueba:**
1. Pedido simple: productos + dirección + envío Standard
2. Pedido completo: productos + Express + regalo + envoltura + mensaje + notas
3. Verificar cálculo de total con diferentes métodos de envío
4. Verificar resumen muestra toda la información

---

### HU-015: Validación en Cadena de Pedidos (Patrón Chain of Responsibility)

**Como** sistema de e-commerce
**Quiero** validar pedidos a través de múltiples verificaciones secuenciales
**Para** asegurar que solo se procesen pedidos válidos

**Criterios de Aceptación:**
- ✓ Validación de stock: verificar disponibilidad de productos
- ✓ Validación de dirección: verificar dirección de envío válida
- ✓ Validación de monto: verificar monto entre $10 y $5000
- ✓ Validación de método de pago: verificar método de pago autorizado
- ✓ Las validaciones se ejecutan en secuencia (cadena)
- ✓ Si una validación falla, se detiene la cadena y se reporta el error
- ✓ Si todas las validaciones pasan, el pedido se marca como válido
- ✓ Cada validador muestra mensaje de su verificación

**Prioridad:** Alta
**Estimación:** 8 puntos
**Dependencias:** HU-014

**Notas Técnicas:**
- Paquete: `patrones.comportamiento.chain`
- Implementar patrón Chain of Responsibility con `ValidadorPedido` abstracto
- Validadores concretos: `ValidadorStock`, `ValidadorDireccion`, `ValidadorMontoPedido`, `ValidadorMetodoPago`
- Cada validador tiene referencia al siguiente en la cadena
- Método setSiguiente() para configurar la cadena
- Método validar() retorna boolean y llama validarSiguiente()
- Dependencia: requiere importar `patrones.creacional.builder.Pedido`
- Imports requeridos en Main:
  ```java
  import patrones.comportamiento.chain.ValidadorPedido;
  import patrones.comportamiento.chain.ValidadorStock;
  import patrones.comportamiento.chain.ValidadorDireccion;
  import patrones.comportamiento.chain.ValidadorMontoPedido;
  import patrones.comportamiento.chain.ValidadorMetodoPago;
  ```

**Casos de Prueba:**
1. Pedido válido: pasar todas las validaciones
2. Pedido con monto < $10: fallar en ValidadorMontoPedido
3. Pedido con monto > $5000: fallar en ValidadorMontoPedido
4. Verificar que validaciones se ejecutan en orden correcto

---

## Épica 8: Integración con Proveedores de Envío

### HU-016: Integrar Múltiples Sistemas de Envío (Patrón Adapter)

**Como** administrador del sistema
**Quiero** integrar diferentes proveedores de envío con APIs diferentes
**Para** ofrecer opciones de envío a los clientes sin cambiar mi código

**Criterios de Aceptación:**
- ✓ Integrar sistema DHL (unidades en kg, métodos específicos DHL)
- ✓ Integrar sistema FedEx (unidades en libras, métodos específicos FedEx)
- ✓ Integrar sistema Correos (unidades en gramos, métodos específicos Correos)
- ✓ Todos los sistemas usan interfaz común ServicioEnvio
- ✓ Los adaptadores convierten automáticamente las unidades de peso
- ✓ Calcular costo de envío según proveedor y peso
- ✓ Obtener estado del envío de manera uniforme
- ✓ El código cliente usa la misma interfaz para todos los proveedores

**Prioridad:** Alta
**Estimación:** 8 puntos
**Dependencias:** HU-014

**Notas Técnicas:**
- Paquete: `patrones.estructural.adapter`
- Implementar patrón Adapter con interfaz `ServicioEnvio` (Target)
- Sistemas externos (Adaptees): `SistemaDHL`, `SistemaFedEx`, `SistemaCorreos`
- Adaptadores: `AdaptadorDHL`, `AdaptadorFedEx`, `AdaptadorCorreos`
- Conversiones: 1 kg = 2.20462 lbs, 1 kg = 1000 g
- Cada sistema tiene tarifas diferentes
- Imports requeridos en Main:
  ```java
  import patrones.estructural.adapter.ServicioEnvio;
  import patrones.estructural.adapter.SistemaDHL;
  import patrones.estructural.adapter.SistemaFedEx;
  import patrones.estructural.adapter.SistemaCorreos;
  import patrones.estructural.adapter.AdaptadorDHL;
  import patrones.estructural.adapter.AdaptadorFedEx;
  import patrones.estructural.adapter.AdaptadorCorreos;
  ```

**Casos de Prueba:**
1. Enviar paquete de 2.5 kg con los 3 proveedores
2. Verificar conversiones de unidades correctas
3. Verificar cálculo de costos según cada proveedor:
   - DHL: $8 base + $2/kg = $13.00
   - FedEx: $10 base + $1.50/lb ≈ $18.27
   - Correos: $5 base + $0.01/g = $30.00
4. Obtener estado de envío de cada proveedor

---

## Resumen Actualizado de Prioridades

### Alta (16 historias)
- HU-001 a HU-012: Historias originales
- HU-013: Decorator de productos
- HU-014: Builder de pedidos
- HU-015: Chain of Responsibility validación
- HU-016: Adapter sistemas de envío

---

## Estimación Total Actualizada

**Total Puntos:** 78 puntos (46 originales + 32 nuevos)

### Sprint 3 (32 puntos) - NUEVOS PATRONES
- Épica 6: Personalización de Productos (8 pts)
- Épica 7: Gestión Avanzada de Pedidos (16 pts)
- Épica 8: Integración con Proveedores (8 pts)

---

## Patrones de Diseño Implementados (8 Total)

### Patrones Creacionales:
1. **Singleton** (HU-001): DatabaseConnection - instancia única de BD
2. **Factory** (HU-002): ProductoFactory - creación de Libro y Electronico
3. **Builder** (HU-014): PedidoBuilder - construcción de pedidos complejos

### Patrones Estructurales:
4. **Decorator** (HU-013): ProductoDecorador - agregar funcionalidades a productos
5. **Adapter** (HU-016): Adaptadores de envío - integrar sistemas externos

### Patrones de Comportamiento:
6. **Observer** (HU-004, HU-005): Tienda/Cliente - notificaciones de ofertas
7. **Strategy** (HU-007-HU-010): EstrategiaPago - diferentes métodos de pago
8. **Chain of Responsibility** (HU-015): ValidadorPedido - validación en cadena

---

## Resumen Ejecutivo del Proyecto

### Métricas del Proyecto:
- **Total de Historias de Usuario:** 16
- **Total de Puntos de Historia:** 78 puntos
- **Patrones Implementados:** 8 (3 Creacionales + 2 Estructurales + 3 Comportamiento)
- **Clases Totales:** 31 clases organizadas en 8 paquetes
- **Líneas de Código Main.java:** ~250 líneas de demostración

### Estado del Proyecto:
- ✅ **Refactorización completada**: Estructura organizada por paquetes
- ✅ **Compilación exitosa**: Sin errores ni warnings
- ✅ **Demostración funcional**: Los 8 patrones funcionan correctamente
- ✅ **Documentación actualizada**: CLAUDE.md, diagramas UML y este documento

### Próximos Pasos Recomendados:
1. **Testing**: Implementar pruebas unitarias con JUnit para cada patrón
2. **CI/CD**: Configurar pipeline de integración continua
3. **JavaDoc**: Agregar documentación JavaDoc a todas las clases públicas
4. **Persistencia**: Implementar persistencia real con JPA/Hibernate
5. **API REST**: Exponer funcionalidad a través de Spring Boot REST API
6. **Frontend**: Crear interfaz web con React o Angular

### Tecnologías Utilizadas:
- **Lenguaje:** Java (versión compatible con Java 8+)
- **Organización:** Package-based architecture
- **Patrones:** GoF (Gang of Four) Design Patterns
- **Documentación:** PlantUML para diagramas, Markdown para docs
- **IDE Recomendado:** IntelliJ IDEA, Eclipse, VS Code con Java Extension Pack

### Guía de Compilación y Ejecución:

**Opción 1: Compilación Manual (Desde raíz del proyecto)**
```bash
# Windows
javac -d out -encoding UTF-8 src\Main.java src\patrones\creacional\**\*.java src\patrones\estructural\**\*.java src\patrones\comportamiento\**\*.java
java -cp out Main

# Linux/Mac
javac -d out -encoding UTF-8 src/Main.java src/patrones/creacional/**/*.java src/patrones/estructural/**/*.java src/patrones/comportamiento/**/*.java
java -cp out Main
```

**Opción 2: Usar find para compilar todos los archivos**
```bash
# Linux/Mac
find src -name "*.java" -print | xargs javac -d out -encoding UTF-8 -cp src
java -cp out Main

# Windows (PowerShell)
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { javac -d out -encoding UTF-8 -cp src $_.FullName }
java -cp out Main
```

**Opción 3: Desde IntelliJ IDEA**
1. Abrir el proyecto en IntelliJ IDEA
2. Marcar `src/` como "Sources Root" (clic derecho → Mark Directory as → Sources Root)
3. Ejecutar Main.java (clic derecho → Run 'Main.main()')

**Verificación de Compilación Exitosa:**
```bash
# Debe crear la siguiente estructura en out/:
out/
├── Main.class
└── patrones/
    ├── creacional/
    │   ├── singleton/DatabaseConnection.class
    │   ├── factory/Producto.class, Libro.class, etc.
    │   └── builder/Pedido.class, Pedido$PedidoBuilder.class
    ├── estructural/
    │   ├── decorator/ProductoDecorador.class, etc.
    │   └── adapter/ServicioEnvio.class, etc.
    └── comportamiento/
        ├── observer/Observer.class, Cliente.class, Tienda.class
        ├── strategy/EstrategiaPago.class, etc.
        └── chain/ValidadorPedido.class, etc.
```

**Salida Esperada al Ejecutar:**
```
=================================================
DEMOSTRACIÓN DE PATRONES DE DISEÑO EN JAVA
=================================================

>>> 1. PATRÓN SINGLETON <<<
...
>>> 2. PATRÓN FACTORY <<<
...
>>> 3. PATRÓN OBSERVER <<<
...
>>> 4. PATRÓN STRATEGY <<<
...
>>> 5. PATRÓN DECORATOR <<<
...
>>> 6. PATRÓN BUILDER <<<
...
>>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<
...
>>> 8. PATRÓN ADAPTER <<<
...
=================================================
FIN DE LA DEMOSTRACIÓN - 8 PATRONES IMPLEMENTADOS
=================================================
```

---

*Documento actualizado: Octubre 2025 - Versión 2.0 con 8 Patrones y Estructura Refactorizada*
