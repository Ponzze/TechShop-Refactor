package Refactorizacion;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorPedidosTest {

    @Test
    public void testEvaluarEnvioLimite() {
        GestorPedidos gestor = new GestorPedidos();

        // Probamos exactamente el valor límite (5) que antes fallaba
        String resultado = gestor.evaluarEnvio(5);

        // Comprobamos que el resultado es el esperado
        assertEquals("Envio Descuento", resultado, "Con 5 productos debería aplicarse el Envío Descuento");
    }

    @Test
    public void testCalcularTotalConImpuestos() {
        GestorPedidos gestor = new GestorPedidos();
        Producto[] carrito = new Producto[3];

        // Preparamos los datos de prueba
        carrito[0] = new Producto("Placa Base", 100, 1); // Componente (21%) -> 121.0
        carrito[1] = new Producto("Teclado", 50, 2);     // Periférico (10%) -> 55.0
        carrito[2] = new Producto("Montaje", 40, 3);     // Servicio (0%) -> 40.0

        // Ejecutamos el método
        double total = gestor.calcularTotalPedido(carrito);

        // 121.0 + 55.0 + 40.0 = 216.0
        // El 0.01 es el margen de error aceptado al trabajar con decimales (double)
        assertEquals(999.0, total, 0.01, "El cálculo total con impuestos falla");
    }
}