package Refactorizacion;

public class Main {

    public static void main(String[] args) {
        GestorPedidos g = new GestorPedidos();

        // Array con huecos (nuestro código defensivo ahora evitará el NullPointerException)
        Producto[] lista = new Producto[3];
        lista[0] = new Producto("Intel i9", 450, 1);
        lista[1] = new Producto("Razer Mouse", 50, 2);
        // lista[2] es NULL

        System.out.println("Iniciando procesamiento...");

        // Llamamos al nuevo método renombrado, que ahora devuelve un valor
        double totalPedido = g.calcularTotalPedido(lista);

        // Imprimimos el resultado que antes estaba dentro de la lógica de negocio
        System.out.println("El coste total del pedido es: " + totalPedido);

        // Probamos la corrección del bug de límites
        System.out.println("Tipo de envío para 5 productos: " + g.evaluarEnvio(5));
    }
}
