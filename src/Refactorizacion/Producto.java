package Refactorizacion;

/**
 * Representa un producto disponible en el catálogo de TechShop.
 * * @author Manuel Ponce
 */

public class Producto {

    private String nombre;
    private double precio;
    private int tipo; // 1 = Componente, 2 = Periférico, 3 = Servicio

    /**
     *
     * @param nombre el nombre descriptivo del producto.
     * @param precio El precio base del producto antes de los impuestos
     * @param tipo El código numérico que identifica la categoria del producto.
     */

    public Producto(String nombre, double precio, int tipo) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
    }

    /**
     * Obtiene el nombre del producto
     * @return El nombre actual del producto en formato de texto
     */

    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio base del producto
     * @return El precio del producto sin impuestos
     */

    public double getPrecio() {
        return precio;
    }

    /**
     * Obtiene la categoría a la que pertenece el producto.
     * * @return El código numérico del tipo de producto.
     */

    public int getTipo() {
        return tipo;
    }

}
