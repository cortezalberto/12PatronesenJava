import patrones.creacional.singleton.DatabaseConnection;
import patrones.creacional.factory.*;
import patrones.creacional.builder.Pedido;
import patrones.creacional.prototype.*;
import patrones.estructural.decorator.*;
import patrones.estructural.adapter.*;
import patrones.estructural.composite.*;
import patrones.comportamiento.observer.*;
import patrones.comportamiento.strategy.*;
import patrones.comportamiento.chain.*;
import patrones.comportamiento.template.*;
import patrones.comportamiento.state.*;

import java.util.Arrays;
import java.util.List;

/**
 * Demostración completa de 12 patrones de diseño en Java
 * Contexto: Sistema de comercio electrónico
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("DEMOSTRACIÓN DE 12 PATRONES DE DISEÑO EN JAVA");
        System.out.println("=====================================================\n");

        // ============================================
        // 1. PATRÓN SINGLETON - Conexión a BD
        // ============================================
        System.out.println(">>> 1. PATRÓN SINGLETON <<<");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println("¿Son la misma instancia? " + (db1 == db2));
        db1.query("SELECT * FROM usuarios");
        System.out.println();

        // ============================================
        // 2. PATRÓN FACTORY - Crear productos
        // ============================================
        System.out.println(">>> 2. PATRÓN FACTORY <<<");
        Libro libro1 = ProductoFactory.crearLibro("Cien Años de Soledad", 25.99, "Gabriel García Márquez");
        Libro libro2 = ProductoFactory.crearLibro("Don Quijote", 19.99, "Miguel de Cervantes");
        Electronico laptop = ProductoFactory.crearElectronico("Laptop HP", 899.99, 24);
        Electronico telefono = ProductoFactory.crearElectronico("iPhone 15", 999.99, 12);

        libro1.mostrarInfo();
        libro2.mostrarInfo();
        laptop.mostrarInfo();
        telefono.mostrarInfo();
        System.out.println();

        // ============================================
        // 3. PATRÓN OBSERVER - Sistema de notificaciones
        // ============================================
        System.out.println(">>> 3. PATRÓN OBSERVER <<<");
        Tienda tienda = new Tienda("TechStore");

        Cliente cliente1 = new Cliente("Juan Pérez");
        Cliente cliente2 = new Cliente("María López");
        Cliente cliente3 = new Cliente("Carlos Gómez");

        tienda.suscribir(cliente1);
        tienda.suscribir(cliente2);
        tienda.suscribir(cliente3);

        tienda.nuevaOferta("50% descuento en laptops");

        System.out.println();
        tienda.desuscribir(cliente2);
        System.out.println();

        tienda.nuevaOferta("Black Friday: Todo al 70% de descuento");
        System.out.println();

        // ============================================
        // 4. PATRÓN STRATEGY - Diferentes formas de pago
        // ============================================
        System.out.println(">>> 4. PATRÓN STRATEGY <<<");

        // Carrito 1 - Pago con tarjeta
        CarritoCompra carrito1 = new CarritoCompra();
        carrito1.agregarProducto(libro1);
        carrito1.agregarProducto(laptop);
        carrito1.setEstrategiaPago(new PagoTarjeta("4532-1234-5678-9012"));
        carrito1.checkout();

        // Carrito 2 - Pago en efectivo
        CarritoCompra carrito2 = new CarritoCompra();
        carrito2.agregarProducto(telefono);
        carrito2.agregarProducto(libro2);
        carrito2.setEstrategiaPago(new PagoEfectivo());
        carrito2.checkout();

        // Carrito 3 - Pago con PayPal
        CarritoCompra carrito3 = new CarritoCompra();
        carrito3.agregarProducto(laptop);
        carrito3.agregarProducto(telefono);
        carrito3.setEstrategiaPago(new PagoPayPal("usuario@email.com"));
        carrito3.checkout();

        // ============================================
        // 5. PATRÓN DECORATOR - Agregar funcionalidades a productos
        // ============================================
        System.out.println(">>> 5. PATRÓN DECORATOR <<<");

        // Producto simple
        Electronico tablet = ProductoFactory.crearElectronico("iPad Pro", 799.99, 12);
        tablet.mostrarInfo();
        System.out.println("Precio base: $" + tablet.getPrecio() + "\n");

        // Producto con envoltura de regalo
        Producto tabletConEnvoltura = new EnvolturaRegaloDecorador(tablet);
        System.out.println("Con decorador de envoltura:");
        tabletConEnvoltura.mostrarInfo();
        System.out.println("Precio total: $" + tabletConEnvoltura.getPrecio() + "\n");

        // Producto con múltiples decoradores
        Electronico laptopPremium = ProductoFactory.crearElectronico("MacBook Pro", 1499.99, 12);
        Producto laptopConSeguro = new SeguroDecorador(laptopPremium);
        Producto laptopConGarantia = new GarantiaExtendidaDecorador(laptopConSeguro, 24);
        Producto laptopCompleta = new EnvolturaRegaloDecorador(laptopConGarantia);

        System.out.println("Producto con múltiples decoradores:");
        laptopCompleta.mostrarInfo();
        System.out.printf("Precio total: $%.2f\n", laptopCompleta.getPrecio());
        System.out.println();

        // ============================================
        // 6. PATRÓN BUILDER - Construir pedidos complejos
        // ============================================
        System.out.println(">>> 6. PATRÓN BUILDER <<<");

        // Pedido simple
        List<Producto> productos1 = Arrays.asList(libro1, tablet);
        Pedido pedido1 = new Pedido.PedidoBuilder(productos1, "Calle Principal 123, Madrid")
                .conMetodoEnvio("Standard")
                .construir();

        pedido1.mostrarResumen();
        System.out.printf("Total del pedido: $%.2f\n", pedido1.calcularTotal());
        System.out.println();

        // Pedido complejo con todas las opciones
        List<Producto> productos2 = Arrays.asList(laptop, telefono);
        Pedido pedido2 = new Pedido.PedidoBuilder(productos2, "Avenida Libertad 456, Barcelona")
                .conMetodoEnvio("Express")
                .esRegaloFlag(true)
                .conEnvolturaRegalo(true)
                .conMensajeRegalo("¡Feliz cumpleaños!")
                .conNotasEspeciales("Entregar por la mañana")
                .construir();

        pedido2.mostrarResumen();
        System.out.printf("Total del pedido: $%.2f\n", pedido2.calcularTotal());
        System.out.println();

        // ============================================
        // 7. PATRÓN CHAIN OF RESPONSIBILITY - Validar pedidos
        // ============================================
        System.out.println(">>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<");

        // Configurar la cadena de validadores
        ValidadorStock validadorStock = new ValidadorStock();
        ValidadorDireccion validadorDireccion = new ValidadorDireccion();
        ValidadorMontoPedido validadorMonto = new ValidadorMontoPedido();
        ValidadorMetodoPago validadorPago = new ValidadorMetodoPago();

        validadorStock.setSiguiente(validadorDireccion);
        validadorDireccion.setSiguiente(validadorMonto);
        validadorMonto.setSiguiente(validadorPago);

        System.out.println("\n=== VALIDANDO PEDIDO 1 ===");
        boolean pedido1Valido = validadorStock.validar(pedido1);
        if (pedido1Valido) {
            System.out.println("\n[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]\n");
        } else {
            System.out.println("\n[X][X][X] PEDIDO RECHAZADO [X][X][X]\n");
        }

        System.out.println("=== VALIDANDO PEDIDO 2 ===");
        boolean pedido2Valido = validadorStock.validar(pedido2);
        if (pedido2Valido) {
            System.out.println("\n[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]\n");
        } else {
            System.out.println("\n[X][X][X] PEDIDO RECHAZADO [X][X][X]\n");
        }

        // ============================================
        // 8. PATRÓN ADAPTER - Integrar sistemas de envío
        // ============================================
        System.out.println(">>> 8. PATRÓN ADAPTER <<<");

        double peso = 2.5; // kg
        String destino = "Madrid, España";

        // Usar DHL a través del adaptador
        System.out.println("\n--- Envío con DHL ---");
        SistemaDHL dhl = new SistemaDHL();
        ServicioEnvio servicioDHL = new AdaptadorDHL(dhl);
        servicioDHL.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioDHL.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioDHL.obtenerEstado());

        // Usar FedEx a través del adaptador
        System.out.println("\n--- Envío con FedEx ---");
        SistemaFedEx fedex = new SistemaFedEx();
        ServicioEnvio servicioFedEx = new AdaptadorFedEx(fedex);
        servicioFedEx.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioFedEx.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioFedEx.obtenerEstado());

        // Usar Correos a través del adaptador
        System.out.println("\n--- Envío con Correos ---");
        SistemaCorreos correos = new SistemaCorreos();
        ServicioEnvio servicioCorreos = new AdaptadorCorreos(correos);
        servicioCorreos.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioCorreos.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioCorreos.obtenerEstado());

        // ============================================
        // 9. PATRÓN PROTOTYPE - Clonar productos
        // ============================================
        System.out.println(">>> 9. PATRÓN PROTOTYPE <<<");

        RegistroPrototipos registro = RegistroPrototipos.getInstance();

        // Clonar y personalizar una laptop
        ProductoPrototype laptop1 = registro.obtenerPrototipo("laptop");
        laptop1.setNombre("Laptop Gaming");
        laptop1.setPrecio(1299.99);
        laptop1.agregarEspecificacion("RAM", "16GB");
        laptop1.agregarEspecificacion("GPU", "NVIDIA RTX 3060");

        System.out.println("\n--- Producto clonado y personalizado ---");
        laptop1.mostrarInfo();

        // Clonar otro producto del mismo prototipo
        ProductoPrototype laptop2 = registro.obtenerPrototipo("laptop");
        laptop2.setNombre("Laptop Oficina");
        laptop2.setPrecio(899.99);

        System.out.println("\n--- Otro producto del mismo prototipo ---");
        laptop2.mostrarInfo();

        // Demostrar que son instancias diferentes
        System.out.println("\n¿Son el mismo objeto? " + (laptop1 == laptop2));
        System.out.println();

        // ============================================
        // 10. PATRÓN COMPOSITE - Categorías y Paquetes
        // ============================================
        System.out.println(">>> 10. PATRÓN COMPOSITE <<<");

        // Crear categorías
        Categoria electronica = new Categoria("Electrónica");
        Categoria computadoras = new Categoria("Computadoras");
        Categoria accesorios = new Categoria("Accesorios");

        // Agregar productos a categorías
        computadoras.agregar(new ProductoItem("MacBook Pro", 1499.99, "Laptop profesional"));
        computadoras.agregar(new ProductoItem("Dell XPS", 1299.99, "Laptop ultraligera"));

        accesorios.agregar(new ProductoItem("Mouse Logitech", 29.99, "Mouse inalámbrico"));
        accesorios.agregar(new ProductoItem("Teclado Mecánico", 89.99, "RGB retroiluminado"));

        // Crear jerarquía
        electronica.agregar(computadoras);
        electronica.agregar(accesorios);

        System.out.println("\n--- Estructura del catálogo ---");
        electronica.mostrarDetalle(0);

        // Crear paquete con descuento
        PaqueteProductos paqueteGamer = new PaqueteProductos("Paquete Gamer", 15.0);
        paqueteGamer.agregar(new ProductoItem("Laptop Gaming", 1299.99, "Alto rendimiento"));
        paqueteGamer.agregar(new ProductoItem("Mouse Gaming", 59.99, "12000 DPI"));
        paqueteGamer.agregar(new ProductoItem("Auriculares", 79.99, "Sonido 7.1"));

        System.out.println("\n--- Paquete especial ---");
        paqueteGamer.mostrarDetalle(0);
        System.out.println();

        // ============================================
        // 11. PATRÓN TEMPLATE METHOD - Procesamiento de Pedidos
        // ============================================
        System.out.println(">>> 11. PATRÓN TEMPLATE METHOD <<<");

        // Procesar pedido nacional
        ProcesadorPedido procesadorNacional = new ProcesadorPedidoNacional();
        procesadorNacional.procesarPedido("ORD-001-NAC", 500.00);

        // Procesar pedido internacional
        ProcesadorPedido procesadorInternacional = new ProcesadorPedidoInternacional();
        procesadorInternacional.procesarPedido("ORD-002-INT", 750.00);

        // Procesar pedido express
        ProcesadorPedido procesadorExpress = new ProcesadorPedidoExpress();
        procesadorExpress.procesarPedido("ORD-003-EXP", 300.00);

        // ============================================
        // 12. PATRÓN STATE - Gestión de Estados de Pedido
        // ============================================
        System.out.println(">>> 12. PATRÓN STATE <<<");

        // Crear pedido y avanzar por los estados
        PedidoContext pedidoState = new PedidoContext("ORD-STATE-001", 899.99);

        System.out.println("\n--- Flujo normal del pedido ---");
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Nuevo -> Confirmado
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Confirmado -> Enviado
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Enviado -> Entregado
        pedidoState.mostrarEstado();

        System.out.println("\n--- Intentar avanzar desde estado final ---");
        pedidoState.avanzar(); // Ya está entregado

        // Crear otro pedido y cancelarlo
        System.out.println("\n--- Flujo de cancelación ---");
        PedidoContext pedidoCancelado = new PedidoContext("ORD-STATE-002", 450.00);
        pedidoCancelado.mostrarEstado();

        pedidoCancelado.avanzar(); // Nuevo -> Confirmado
        pedidoCancelado.mostrarEstado();

        pedidoCancelado.cancelar(); // Cancelar desde Confirmado
        pedidoCancelado.mostrarEstado();

        System.out.println("\n--- Intentar operaciones en pedido cancelado ---");
        pedidoCancelado.avanzar();
        pedidoCancelado.cancelar();

        System.out.println("\n=====================================================");
        System.out.println("FIN DE LA DEMOSTRACIÓN - 12 PATRONES IMPLEMENTADOS");
        System.out.println("=====================================================");
        System.out.println("\nPATRONES IMPLEMENTADOS:");
        System.out.println("Creacionales: Singleton, Factory, Builder, Prototype");
        System.out.println("Estructurales: Decorator, Adapter, Composite");
        System.out.println("Comportamiento: Observer, Strategy, Chain, Template, State");
    }
}
