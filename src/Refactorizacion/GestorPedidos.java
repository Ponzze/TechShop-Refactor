package Refactorizacion;

/**
 * Gestiona las operaciones relacionadas con los pedidos de la tienda.
 *
 * @author Manuel Ponce
 */
public class GestorPedidos {

    // Constantes para eliminar los números mágicos
    private static final int TIPO_COMPONENTE = 1;
    private static final int TIPO_PERIFERICO = 2;
    private static final int TIPO_SERVICIO = 3;

    private static final double IVA_COMPONENTE = 1.21;
    private static final double IVA_PERIFERICO = 1.10;

    /**
     * Calcula el coste total de un pedido aplicando los impuestos correspondientes
     * según el tipo de cada producto.
     *
     * @param productos Array que contiene los productos del pedido a calcular.
     * @return El importe total del pedido con los impuestos ya sumados.
     */
    public double calcularTotalPedido(Producto[] productos) {
        double total = 0;

        for (int i = 0; i < productos.length; i++) {
            // Programación defensiva: evitamos el NullPointerException
            if (productos[i] != null) {

                // Usamos las constantes y los getters para mantener el Clean Code
                if (productos[i].getTipo() == TIPO_COMPONENTE) {
                    total += productos[i].getPrecio() * IVA_COMPONENTE;
                } else if (productos[i].getTipo() == TIPO_PERIFERICO) {
                    total += productos[i].getPrecio() * IVA_PERIFERICO;
                } else if (productos[i].getTipo() == TIPO_SERVICIO) {
                    total += productos[i].getPrecio(); // Servicios no tienen IVA añadido aquí
                }
            }
        }

        try {
            // Simulación de error legacy
            int check = 10 / 0;
        } catch (Exception e) {
            // Evitamos silenciar la excepción mostrando un mensaje de error
            System.err.println("Error de conexión con la base de datos legacy: " + e.getMessage());
        }

        // Devolvemos el resultado en lugar de imprimirlo
        return total;
    }

    /**
     * Evalúa el tipo de envío aplicable según la cantidad de productos en el pedido.
     *
     * @param numeroProductos La cantidad total de productos comprados.
     * @return Un texto indicando la categoría de envío asignada.
     */
    public String evaluarEnvio(int numeroProductos) {
        // Corrección del bug de límites añadiendo el operador de igualdad (>=)
        if (numeroProductos < 5) {
            return "Envio Estandar";
        } else if (numeroProductos >= 5 && numeroProductos < 10) {
            return "Envio Descuento";
        } else {
            return "Envio Premium";
        }
    }
}
