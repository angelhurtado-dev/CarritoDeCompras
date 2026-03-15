import java.util.Objects;

/**
 * Representa un artículo que se puede añadir al carrito de compras.
 */
public class Item {
    // Hiperparámetros definidos como constantes
    public static final double PRECIO_MAXIMO = 10000.0;
    public static final double PRECIO_MINIMO = 0.0;

    private String nombre;
    private double precio;

    /**
     * Constructor de la clase Item.
     * @param nombre Nombre del artículo.
     * @param precio Precio del artículo.
     */
    public Item(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio); // Validamos en el setter
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio validando que no sea negativo ni excesivo.
     * @param precio El precio a establecer.
     * @throws IllegalArgumentException si el precio es inválido.
     */
    public void setPrecio(double precio) {
        if (precio < PRECIO_MINIMO || precio > PRECIO_MAXIMO) {
            throw new IllegalArgumentException("Precio inválido. Debe estar entre " + PRECIO_MINIMO + " y " + PRECIO_MAXIMO);
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " - " + CarritoDeCompras.MONEDA + precio;
    }

    // Necesarios para usar Item como clave en un HashMap
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(nombre, item.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}