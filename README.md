# Patrones de Diseño en Java

Proyecto educacional que demuestra **12 patrones de diseño Gang of Four** en Java en un contexto de comercio electrónico.

## 🎯 Patrones Implementados

### Patrones Creacionales (4)
- ✅ **Singleton**: Instancia única de conexión a base de datos
- ✅ **Factory**: Creación de productos (Libro y Electronico)
- ✅ **Builder**: Construcción de pedidos complejos con opciones personalizables
- ✅ **Prototype**: Clonación de productos para crear variantes personalizadas

### Patrones Estructurales (3)
- ✅ **Decorator**: Agregar funcionalidades a productos (envoltura, seguro, garantía)
- ✅ **Adapter**: Integración de múltiples sistemas de envío con interfaz unificada
- ✅ **Composite**: Gestión jerárquica de categorías y paquetes de productos

### Patrones de Comportamiento (5)
- ✅ **Observer**: Notificaciones a clientes suscritos
- ✅ **Strategy**: Múltiples estrategias de pago intercambiables
- ✅ **Chain of Responsibility**: Validación de pedidos en cadena
- ✅ **Template Method**: Procesamiento de pedidos con flujo personalizable
- ✅ **State**: Gestión de estados del pedido con transiciones válidas

## 🚀 Inicio Rápido

### Requisitos
- Java JDK 8 o superior
- No requiere dependencias externas

### Compilación

```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

En Windows PowerShell:

```powershell
cd src
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName | Out-File -Encoding utf8 sources.txt
javac -encoding UTF-8 @sources.txt
```

### Ejecución

```bash
cd src
java Main
```

## 📁 Estructura del Proyecto

```
patronesJava8-main/
├── src/
│   ├── Main.java                          # Demostración de los 12 patrones
│   └── patrones/
│       ├── creacional/
│       │   ├── singleton/                 # Patrón Singleton
│       │   ├── factory/                   # Patrón Factory
│       │   ├── builder/                   # Patrón Builder
│       │   └── prototype/                 # Patrón Prototype (NUEVO)
│       ├── estructural/
│       │   ├── decorator/                 # Patrón Decorator
│       │   ├── adapter/                   # Patrón Adapter
│       │   └── composite/                 # Patrón Composite (NUEVO)
│       └── comportamiento/
│           ├── observer/                  # Patrón Observer
│           ├── strategy/                  # Patrón Strategy
│           ├── chain/                     # Patrón Chain of Responsibility
│           ├── template/                  # Patrón Template Method (NUEVO)
│           └── state/                     # Patrón State (NUEVO)
├── README.md                              # Este archivo
├── README_JAVA.md                         # Documentación detallada
├── CLAUDE.md                              # Guía para Claude Code
├── HISTORIAS_USUARIOS.md                  # User stories completas
├── diagrama_clases.puml                   # Diagrama UML de clases
└── diagrama_secuencia.puml                # Diagrama UML de secuencia
```

## 📚 Documentación

- **[README_JAVA.md](README_JAVA.md)**: Documentación completa con ejemplos de código y explicaciones detalladas
- **[CLAUDE.md](CLAUDE.md)**: Guía de arquitectura y comandos comunes para Claude Code
- **[HISTORIAS_USUARIOS.md](HISTORIAS_USUARIOS.md)**: Historias de usuario detalladas para todos los patrones

## 🎓 Características del Proyecto

- ✨ Implementación pura en Java 8+ (sin frameworks externos)
- 📦 49 archivos Java organizados por tipo de patrón
- 🎯 Cada patrón con implementación completa y funcional
- 💡 Código educativo con comentarios claros
- 🌐 Soporte UTF-8 para caracteres especiales
- 📋 Convenciones Java estándar (camelCase, interfaces, clases abstractas)

## 🏗️ Arquitectura

El proyecto está organizado por **categoría de patrón** siguiendo la clasificación Gang of Four:

- `patrones.creacional.*` - Creación de objetos
- `patrones.estructural.*` - Composición de objetos
- `patrones.comportamiento.*` - Interacción entre objetos

## 💻 Ejemplos de Uso

```java
// Singleton - Conexión única a BD
DatabaseConnection db = DatabaseConnection.getInstance();

// Factory - Crear productos
Libro libro = ProductoFactory.crearLibro("Don Quijote", 19.99, "Cervantes");

// Prototype - Clonar y personalizar productos
RegistroPrototipos registro = RegistroPrototipos.getInstance();
ProductoPrototype laptop = registro.obtenerPrototipo("laptop");
laptop.setNombre("Laptop Gaming");
laptop.setPrecio(1299.99);

// Composite - Categorías y paquetes
Categoria electronica = new Categoria("Electrónica");
electronica.agregar(new ProductoItem("MacBook Pro", 1499.99, "Laptop profesional"));
PaqueteProductos paquete = new PaqueteProductos("Paquete Gamer", 15.0); // 15% descuento

// Observer - Notificaciones
Tienda tienda = new Tienda("TechStore");
Cliente cliente = new Cliente("Juan");
tienda.suscribir(cliente);
tienda.nuevaOferta("50% descuento");

// Strategy - Métodos de pago
CarritoCompra carrito = new CarritoCompra();
carrito.agregarProducto(libro);
carrito.setEstrategiaPago(new PagoTarjeta("4532-1234-5678-9012"));
carrito.checkout();

// Template Method - Procesamiento de pedidos
ProcesadorPedido procesador = new ProcesadorPedidoNacional();
procesador.procesarPedido("ORD-001", 500.00);

// State - Gestión de estados
PedidoContext pedido = new PedidoContext("ORD-001", 899.99);
pedido.avanzar(); // Nuevo → Confirmado
pedido.avanzar(); // Confirmado → Enviado
```

## 📊 Salida del Programa

Al ejecutar `java Main`, verás una demostración completa de todos los patrones:

```
=====================================================
DEMOSTRACIÓN DE 12 PATRONES DE DISEÑO EN JAVA
=====================================================

>>> 1. PATRÓN SINGLETON <<<
Conexión a BD creada: mysql://localhost:3306/midb
¿Son la misma instancia? true

>>> 2. PATRÓN FACTORY <<<
Libro: Cien Años de Soledad | Autor: Gabriel García Márquez | Precio: $25.99

>>> 3. PATRÓN OBSERVER <<<
Cliente Juan Pérez recibió notificación: Nueva oferta: 50% descuento en laptops

>>> 4. PATRÓN STRATEGY <<<
Pagando $925.98 con tarjeta terminada en 9012

>>> 5. PATRÓN DECORATOR <<<
Electrónico: iPad Pro | Garantía: 12 meses | Precio: $799.99
  + Envoltura de regalo ($3.5)

>>> 6. PATRÓN BUILDER <<<
Pedido simple con dirección: Calle Principal 123, Madrid

>>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<
[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]

>>> 8. PATRÓN ADAPTER <<<
DHL: Paquete enviado a Madrid, España (peso: 2.5 kg)

>>> 9. PATRÓN PROTOTYPE <<<
Producto clonado: Laptop Gaming - $1299.99

>>> 10. PATRÓN COMPOSITE <<<
[Categoría] Electrónica (Total: $2919.96)
  [Producto] MacBook Pro - $1499.99

>>> 11. PATRÓN TEMPLATE METHOD <<<
=== PROCESANDO PEDIDO ORD-001-NAC ===
[3] Calculando costos para pedido NACIONAL...

>>> 12. PATRÓN STATE <<<
Pedido ORD-STATE-001: 🆕 NUEVO - Pedido recibido, pendiente de confirmación
✓ Pedido confirmado y en proceso de pago

=====================================================
FIN DE LA DEMOSTRACIÓN - 12 PATRONES IMPLEMENTADOS
=====================================================

PATRONES IMPLEMENTADOS:
Creacionales: Singleton, Factory, Builder, Prototype
Estructurales: Decorator, Adapter, Composite
Comportamiento: Observer, Strategy, Chain, Template, State
```

## 📖 Conceptos Implementados

- **Clases Abstractas**: Para definir contratos parciales
- **Interfaces**: Para definir contratos completos
- **Singleton Thread-Safe**: Usando `synchronized`
- **Static Inner Class**: PedidoBuilder dentro de Pedido
- **Fluent Interface**: Métodos que retornan `this`
- **Generics**: Colecciones tipadas y interfaces genéricas (`Prototype<T>`)
- **Polimorfismo**: Uso extensivo de herencia e interfaces
- **Encapsulación**: Constructores privados, campos protected/private
- **Template Method**: Algoritmo con pasos `final`, `abstract` y hooks
- **State Pattern**: Delegación de comportamiento al estado actual
- **Deep Cloning**: Copia profunda de objetos con copy constructor
- **Composite Pattern**: Estructura de árbol para jerarquías parte-todo

## 🎯 Casos de Uso Demostrados

### Patrones Creacionales
1. **Singleton**: Conexión única compartida a base de datos
2. **Factory**: Creación de libros y electrónicos sin exponer lógica
3. **Builder**: Pedidos simples y complejos con múltiples opciones
4. **Prototype**: Clonar productos base y crear variantes personalizadas

### Patrones Estructurales
5. **Decorator**: Envoltura de regalo (+$3.50), seguro (+10%), garantía extendida
6. **Adapter**: Integración DHL (kg), FedEx (lbs), Correos (gramos)
7. **Composite**: Categorías jerárquicas y paquetes con descuento automático

### Patrones de Comportamiento
8. **Observer**: Sistema de notificaciones de ofertas a clientes suscritos
9. **Strategy**: Pago con tarjeta, efectivo (5% desc), PayPal
10. **Chain**: Validación de stock → dirección → monto ($10-$5000) → pago
11. **Template**: Procesamiento nacional/internacional/express con flujo consistente
12. **State**: Ciclo de vida del pedido (Nuevo → Confirmado → Enviado → Entregado)

## 🔧 Desarrollo

### Compilar todo el proyecto
```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

### Limpiar archivos compilados
```bash
cd src
find . -name "*.class" -delete
rm sources.txt
```

### Ejecutar demostración
```bash
cd src
java Main
```

## 🧪 Testing (Opcional)

Puedes agregar pruebas con JUnit 5:

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {
    @Test
    void testSingleton() {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        assertSame(db1, db2);
    }
}

class PrototypeTest {
    @Test
    void testIndependentClones() {
        RegistroPrototipos registro = RegistroPrototipos.getInstance();
        ProductoPrototype p1 = registro.obtenerPrototipo("laptop");
        ProductoPrototype p2 = registro.obtenerPrototipo("laptop");

        assertNotSame(p1, p2);
        p1.setNombre("Gaming");
        assertNotEquals(p1.getNombre(), p2.getNombre());
    }
}

class StateTest {
    @Test
    void testStateTransitions() {
        PedidoContext pedido = new PedidoContext("TEST-001", 100.0);
        assertEquals("NUEVO", pedido.getEstado().getNombreEstado());

        pedido.avanzar();
        assertEquals("CONFIRMADO", pedido.getEstado().getNombreEstado());
    }
}
```

## 📦 Build Tools (Opcional)

### Maven

Crear `pom.xml`:

```xml
<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.patrones</groupId>
    <artifactId>patrones-diseno</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.9.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

Luego: `mvn clean compile` y `mvn exec:java -Dexec.mainClass="Main"`

### Gradle

Crear `build.gradle`:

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

Luego: `gradle build` y `gradle run`

## 📈 Estadísticas

- **Total de archivos**: 49 clases Java
- **Líneas de código**: ~2,500 líneas
- **Patrones**: 12 patrones Gang of Four
- **Patrones Creacionales**: 4 (Singleton, Factory, Builder, Prototype)
- **Patrones Estructurales**: 3 (Decorator, Adapter, Composite)
- **Patrones de Comportamiento**: 5 (Observer, Strategy, Chain, Template, State)
- **Cobertura**: 100% de funcionalidad demostrada

## 🆕 Novedades - 4 Patrones Adicionales

### Prototype Pattern
- Clonación eficiente de productos
- Registro centralizado de prototipos
- Deep cloning con copy constructor
- **Caso de uso**: Crear variantes de productos sin re-instanciar desde cero

### Composite Pattern
- Jerarquías de categorías y subcategorías
- Paquetes de productos con descuentos automáticos
- Cálculo recursivo de precios totales
- **Caso de uso**: Organizar catálogo y crear bundles promocionales

### Template Method Pattern
- Flujo consistente para procesar pedidos
- Pasos personalizables por tipo de pedido
- Hook methods para verificaciones opcionales
- **Caso de uso**: Pedidos nacionales, internacionales y express con lógica común

### State Pattern
- Estados del pedido: Nuevo → Confirmado → Enviado → Entregado
- Transiciones válidas manejadas por cada estado
- Comportamiento específico por estado
- **Caso de uso**: Modelar ciclo de vida del pedido con reglas de negocio

## 🤝 Contribuciones

Este es un proyecto educacional. Las contribuciones son bienvenidas siguiendo las convenciones de Java y manteniendo la claridad del código.

## 📝 Próximos Pasos

1. ✅ Implementar 12 patrones Gang of Four - **Completado**
2. ✅ Documentación completa - **Completado**
3. ⏳ Agregar pruebas unitarias con JUnit 5
4. ⏳ Agregar Javadoc a todas las clases
5. ⏳ Configurar Maven/Gradle
6. ⏳ Crear API REST con Spring Boot
7. ⏳ Integrar persistencia con JPA/Hibernate
8. ⏳ Agregar más patrones (Facade, Proxy, Command, Iterator, etc.)

## 📚 Recursos de Aprendizaje

- **Gang of Four**: "Design Patterns: Elements of Reusable Object-Oriented Software"
- **Head First Design Patterns**: Libro muy didáctico
- **Refactoring Guru**: https://refactoring.guru/design-patterns/java
- **Java Design Patterns**: https://java-design-patterns.com/
- **Source Making**: https://sourcemaking.com/design_patterns

## 🎓 Aplicaciones y Extensiones

Este proyecto puede ser extendido para:
- Implementar más patrones Gang of Four (Facade, Proxy, Command, Iterator, Mediator, etc.)
- Agregar persistencia con JPA/Hibernate
- Crear una API REST con Spring Boot
- Implementar pruebas unitarias con JUnit 5
- Agregar documentación Javadoc completa

## 📄 Licencia

Proyecto educacional de código abierto para el aprendizaje de patrones de diseño.

---

**Desarrollado con fines educativos** - Octubre 2025

**Stack**: Java 8+ | Sin frameworks | 12 Design Patterns | Gang of Four

**Patrones**: Singleton • Factory • Builder • Prototype • Decorator • Adapter • Composite • Observer • Strategy • Chain • Template • State
