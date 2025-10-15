# Patrones de Diseño en Java

Este es un proyecto educacional que demuestra **12 patrones de diseño Gang of Four** en Java en un contexto de comercio electrónico.

## Patrones Implementados

### Patrones Creacionales (4):
1. **Singleton**: DatabaseConnection - instancia única de conexión a base de datos
2. **Factory**: ProductoFactory - crea productos Libro y Electronico
3. **Builder**: PedidoBuilder - construye pedidos complejos con múltiples opciones
4. **Prototype**: ProductoPrototype + RegistroPrototipos - clona productos para crear variantes

### Patrones Estructurales (3):
5. **Decorator**: ProductoDecorador - agrega funcionalidades a productos (envoltura de regalo, seguro, garantía extendida)
6. **Adapter**: Adaptadores de envío - integra DHL, FedEx y Correos con interfaz unificada
7. **Composite**: ComponenteCatalogo - maneja jerarquías de categorías y paquetes de productos

### Patrones de Comportamiento (5):
8. **Observer**: Tienda/Cliente - notifica clientes suscritos de nuevas ofertas
9. **Strategy**: EstrategiaPago - diferentes métodos de pago (tarjeta, efectivo, PayPal)
10. **Chain of Responsibility**: ValidadorPedido - valida pedidos a través de verificaciones secuenciales
11. **Template Method**: ProcesadorPedido - define flujo de procesamiento con pasos personalizables
12. **State**: EstadoPedido - gestiona transiciones de estados del pedido

## Estructura del Proyecto

```
patronesJava8-main/
├── src/
│   ├── Main.java                                    # Punto de entrada
│   └── patrones/
│       ├── creacional/                              # Patrones Creacionales
│       │   ├── singleton/
│       │   │   └── DatabaseConnection.java
│       │   ├── factory/
│       │   │   ├── Producto.java                    # Clase base abstracta
│       │   │   ├── Libro.java
│       │   │   ├── Electronico.java
│       │   │   └── ProductoFactory.java
│       │   └── builder/
│       │       └── Pedido.java                      # Contiene clase PedidoBuilder estática
│       ├── estructural/                             # Patrones Estructurales
│       │   ├── decorator/
│       │   │   ├── ProductoDecorador.java           # Decorador base abstracto
│       │   │   ├── EnvolturaRegaloDecorador.java
│       │   │   ├── SeguroDecorador.java
│       │   │   └── GarantiaExtendidaDecorador.java
│       │   └── adapter/
│       │       ├── ServicioEnvio.java               # Interfaz Target
│       │       ├── SistemaDHL.java                  # Adaptee
│       │       ├── SistemaFedEx.java                # Adaptee
│       │       ├── SistemaCorreos.java              # Adaptee
│       │       ├── AdaptadorDHL.java
│       │       ├── AdaptadorFedEx.java
│       │       └── AdaptadorCorreos.java
│       └── comportamiento/                          # Patrones de Comportamiento
│           ├── observer/
│           │   ├── Observer.java                    # Interfaz
│           │   ├── Cliente.java
│           │   └── Tienda.java
│           ├── strategy/
│           │   ├── EstrategiaPago.java              # Interfaz
│           │   ├── CarritoCompra.java
│           │   ├── PagoTarjeta.java
│           │   ├── PagoEfectivo.java
│           │   └── PagoPayPal.java
│           └── chain/
│               ├── ValidadorPedido.java             # Clase abstracta
│               ├── ValidadorStock.java
│               ├── ValidadorDireccion.java
│               ├── ValidadorMontoPedido.java
│               └── ValidadorMetodoPago.java
├── README_JAVA.md                                   # Esta documentación
├── README.md                                        # Documentación principal
└── CLAUDE.md                                        # Guía para Claude Code
```

**Total:** 49 archivos Java organizados en 12 paquetes por tipo de patrón

**Documentación adicional:**
- Ver `NUEVOS_PATRONES.md` para detalles completos de los 4 patrones adicionales (Prototype, Composite, Template Method, State)

## Requisitos

- **Java JDK 8 o superior**
- No requiere dependencias externas (usa solo la biblioteca estándar de Java)

## Compilación y Ejecución

### Compilar el proyecto

Desde el directorio raíz del proyecto:

```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

O en Windows PowerShell:

```powershell
cd src
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName | Out-File -Encoding utf8 sources.txt
javac -encoding UTF-8 @sources.txt
```

### Ejecutar la demostración

```bash
cd src
java Main
```

### Salida esperada

El programa mostrará:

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

## Características de la Implementación Java

### Tipos de Clases

- **Clases abstractas**: `Producto`, `ProductoDecorador`, `ValidadorPedido`
- **Interfaces**: `ServicioEnvio`, `Observer`, `EstrategiaPago`
- **Clases concretas**: Implementaciones específicas de cada patrón
- **Clase interna estática**: `PedidoBuilder` dentro de `Pedido`

### Convenciones de Código

- **Nombres de clases**: PascalCase (e.g., `DatabaseConnection`)
- **Nombres de métodos**: camelCase (e.g., `mostrarInfo()`)
- **Nombres de paquetes**: lowercase (e.g., `patrones.creacional.singleton`)
- **Constantes**: UPPER_SNAKE_CASE (e.g., `MONTO_MINIMO`)

### Encapsulación

- Constructores privados para Singleton
- Campos `protected` en clases abstractas
- Campos `private` con getters/setters cuando es necesario
- Métodos `public` para API externa, `protected` para uso interno

## Demostración en Main.java

El archivo `Main.java` ejecuta una demostración completa de los 12 patrones:

1. **Singleton**: Crea dos referencias y verifica que son la misma instancia
2. **Factory**: Crea 2 libros y 2 electrónicos usando ProductoFactory
3. **Observer**: Crea tienda, suscribe 3 clientes, publica ofertas, demuestra desuscripción
4. **Strategy**: 3 carritos con diferentes estrategias de pago (tarjeta, efectivo con descuento 5%, PayPal)
5. **Decorator**: Producto simple, producto con envoltura, producto con múltiples decoradores
6. **Builder**: Pedido simple y pedido complejo con todas las opciones
7. **Chain of Responsibility**: Configura cadena de validadores (Stock → Dirección → Monto → Pago) y valida 2 pedidos
8. **Adapter**: Envía paquetes con DHL, FedEx y Correos usando interfaz unificada
9. **Prototype**: Clona productos desde registro y personaliza variantes independientes
10. **Composite**: Crea jerarquías de categorías y paquetes con descuento automático
11. **Template Method**: Procesa pedidos nacionales, internacionales y express con flujo consistente
12. **State**: Demuestra transiciones de estado del pedido (normal y cancelación)

## Arquitectura de Patrones

### 1. Singleton (DatabaseConnection)

```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private String connectionString;

    private DatabaseConnection() {
        this.connectionString = "mysql://localhost:3306/midb";
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

**Características**:
- Constructor privado
- Método `getInstance()` sincronizado para thread-safety
- Variable estática que mantiene la única instancia

### 2. Factory (ProductoFactory)

```java
public class ProductoFactory {
    public static Libro crearLibro(String nombre, double precio, String autor) {
        return new Libro(nombre, precio, autor);
    }

    public static Electronico crearElectronico(String nombre, double precio, int garantiaMeses) {
        return new Electronico(nombre, precio, garantiaMeses);
    }
}
```

**Características**:
- Métodos estáticos para crear productos
- Encapsula la lógica de creación
- Jerarquía: `Producto` (abstracta) → `Libro`, `Electronico`

### 3. Builder (Pedido + PedidoBuilder)

```java
public class Pedido {
    // Constructor privado
    private Pedido(PedidoBuilder builder) { ... }

    public static class PedidoBuilder {
        public PedidoBuilder(List<Producto> productos, String direccionEnvio) { ... }

        public PedidoBuilder conMetodoEnvio(String metodoEnvio) {
            this.metodoEnvio = metodoEnvio;
            return this; // Fluent interface
        }

        public Pedido construir() {
            return new Pedido(this);
        }
    }
}
```

**Características**:
- Clase interna estática `PedidoBuilder`
- Fluent interface (métodos retornan `this`)
- Constructor privado en `Pedido`

### 4. Decorator (ProductoDecorador)

```java
public abstract class ProductoDecorador extends Producto {
    protected Producto productoDecorado;

    public ProductoDecorador(Producto producto) {
        super(producto.getNombre(), producto.getPrecio());
        this.productoDecorado = producto;
    }
}
```

**Características**:
- Hereda de `Producto` y contiene una referencia a `Producto`
- Decoradores concretos: `EnvolturaRegaloDecorador`, `SeguroDecorador`, `GarantiaExtendidaDecorador`
- Los decoradores son apilables

### 5. Adapter (ServicioEnvio)

```java
public interface ServicioEnvio {
    void enviarPaquete(String direccion, double peso);
    double calcularCosto(String direccion, double peso);
    String obtenerEstado();
}

public class AdaptadorFedEx implements ServicioEnvio {
    private SistemaFedEx sistemaFedEx;
    private static final double KG_TO_LBS = 2.20462;

    public void enviarPaquete(String direccion, double peso) {
        double pesoLibras = peso * KG_TO_LBS;
        sistemaFedEx.sendShipment(direccion, pesoLibras);
    }
}
```

**Características**:
- Interfaz `ServicioEnvio` define API unificada
- Adaptadores convierten unidades (kg ↔ lbs ↔ gramos)
- Sistemas externos: DHL (kg), FedEx (lbs), Correos (gramos)

### 6. Observer (Tienda + Cliente)

```java
public interface Observer {
    void actualizar(String mensaje);
}

public class Tienda {
    private List<Observer> clientes = new ArrayList<>();

    public void suscribir(Observer cliente) { clientes.add(cliente); }
    public void desuscribir(Observer cliente) { clientes.remove(cliente); }
    public void notificarClientes(String mensaje) {
        for (Observer cliente : clientes) {
            cliente.actualizar(mensaje);
        }
    }
}
```

**Características**:
- Interfaz `Observer` con método `actualizar()`
- `Tienda` mantiene lista de observadores
- Notificación sincrónica a todos los suscritos

### 7. Strategy (EstrategiaPago + CarritoCompra)

```java
public interface EstrategiaPago {
    void pagar(double monto);
}

public class CarritoCompra {
    private EstrategiaPago estrategiaPago;

    public void setEstrategiaPago(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public void checkout() {
        // ... validaciones
        estrategiaPago.pagar(total);
    }
}
```

**Características**:
- Interfaz `EstrategiaPago` define contrato de pago
- Estrategias concretas: `PagoTarjeta`, `PagoEfectivo` (5% desc), `PagoPayPal`
- `CarritoCompra` permite cambiar estrategia en runtime

### 8. Chain of Responsibility (ValidadorPedido)

```java
public abstract class ValidadorPedido {
    protected ValidadorPedido siguiente;

    public void setSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
    }

    public abstract boolean validar(Pedido pedido);

    protected boolean validarSiguiente(Pedido pedido) {
        if (siguiente != null) {
            return siguiente.validar(pedido);
        }
        return true;
    }
}
```

**Características**:
- Clase abstracta con referencia al siguiente validador
- Validadores concretos: `ValidadorStock`, `ValidadorDireccion`, `ValidadorMontoPedido`, `ValidadorMetodoPago`
- Cadena configurada con `setSiguiente()`
- Validación se detiene en el primer fallo

## Dependencias entre Paquetes

```
patrones.creacional.factory (Producto)
    ↓
    ├─→ patrones.creacional.builder (Pedido usa List<Producto>)
    ├─→ patrones.estructural.decorator (ProductoDecorador extiende Producto)
    └─→ patrones.comportamiento.strategy (CarritoCompra usa List<Producto>)

patrones.creacional.builder (Pedido)
    ↓
    └─→ patrones.comportamiento.chain (ValidadorPedido valida Pedido)
```

## Características del Proyecto

| Aspecto | Detalle |
|---------|---------|
| **Archivos** | 49 archivos .java organizados en paquetes |
| **Líneas en Main** | ~350 líneas demostrando 12 patrones |
| **Patrones** | 12 patrones Gang of Four implementados |
| **Compilación** | Requiere `javac` (Java Compiler) |
| **Ejecución** | `java Main` desde directorio src |
| **Tipado** | Estático (fuertemente tipado) |
| **Interfaces** | Palabra clave `interface` para contratos |
| **Singleton** | Constructor privado + getInstance() sincronizado |
| **Paquetes** | Declaración `package` explícita por archivo |
| **Generics** | `Prototype<T>`, `List<Producto>`, `Map<String,String>` |

## Conceptos Clave de Java

### Clases Abstractas

```java
public abstract class Producto {
    protected String nombre;
    protected double precio;

    public abstract void mostrarInfo(); // Método abstracto
}
```

### Interfaces

```java
public interface ServicioEnvio {
    void enviarPaquete(String direccion, double peso);
    double calcularCosto(String direccion, double peso);
    String obtenerEstado();
}
```

### Polimorfismo

```java
Producto libro = ProductoFactory.crearLibro("Test", 10.0, "Autor");
Producto decorado = new EnvolturaRegaloDecorador(libro);
decorado.mostrarInfo(); // Polimorfismo en acción
```

### Generics

```java
private List<Producto> productos = new ArrayList<>();
private List<Observer> clientes = new ArrayList<>();
```

## Testing

Para probar patrones individuales, puedes crear clases de prueba:

```java
public class TestSingleton {
    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("¿Misma instancia? " + (db1 == db2)); // true
    }
}
```

## Compilación con Maven (Opcional)

Puedes agregar un `pom.xml` para usar Maven:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.patrones</groupId>
    <artifactId>patrones-diseno</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
    </properties>
</project>
```

## Compilación con Gradle (Opcional)

O usar `build.gradle`:

```gradle
apply plugin: 'java'
apply plugin: 'application'

sourceCompatibility = 1.8
mainClassName = 'Main'

sourceSets {
    main {
        java {
            srcDirs = ['src']
        }
    }
}
```

## Próximos Pasos Sugeridos

1. **Testing**: Agregar pruebas unitarias con JUnit 5
2. **Documentación**: Agregar Javadoc a todas las clases
3. **Logging**: Reemplazar System.out con framework de logging (SLF4J, Log4j2)
4. **Build Tools**: Configurar Maven o Gradle para gestión de dependencias
5. **API REST**: Exponer funcionalidad con Spring Boot
6. **Persistencia**: Integrar con JPA/Hibernate para persistencia real
7. **Streams**: Usar Java 8 Streams para operaciones con colecciones
8. **Programación Funcional**: Aprovechar lambdas y referencias de métodos

## Recursos Adicionales

- **Documentación Principal**: Ver `README.md` para introducción general
- **Diagramas UML**: Ver `diagrama_clases.puml` y `diagrama_secuencia.puml`
- **Historias de Usuario**: Ver `HISTORIAS_USUARIOS.md` y `HISTORIAS_NUEVAS.md` para requisitos completos
- **Nuevos Patrones**: Ver `NUEVOS_PATRONES.md` para detalles de Prototype, Composite, Template Method y State
- **Cambios**: Ver `CAMBIOS_REALIZADOS.md` para resumen de la expansión a 12 patrones
- **Gang of Four**: "Design Patterns: Elements of Reusable Object-Oriented Software"

## Licencia

Proyecto educacional de código abierto para aprendizaje de patrones de diseño.

---

*Proyecto educacional - Octubre 2025*
*Implementa 12 patrones de diseño Gang of Four con sintaxis y convenciones de Java*

**Patrones implementados**: Singleton • Factory • Builder • Prototype • Decorator • Adapter • Composite • Observer • Strategy • Chain • Template • State
