import java.util.HashMap;
import java.util.Map;

/**
 * Entidad independiente que gestiona los ítems comprados y sus cantidades.
 */
public class CarritoDeCompras {
    // Constantes para los textos
    public static final String MONEDA = "€";
    public static final String CABECERA = "--- Detalles del carrito de compras ---";
    
    // Usamos HashMap para escalabilidad (búsquedas O(1)) y para gestionar cantidades
    private Map<Item, Integer> items;

    public CarritoDeCompras() {
        this.items = new HashMap<>();
    }

    /**
     * Añade un ítem al carrito o incrementa su cantidad si ya existe.
     * @param item El artículo a añadir.
     * @param cantidad La cantidad de artículos a añadir.
     */
    public void agregarItem(Item item, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        items.put(item, items.getOrDefault(item, 0) + cantidad);
    }

    /**
     * Elimina un ítem del carrito.
     * @param item El artículo a eliminar.
     * @throws ItemInexistenteException Si el ítem no está en el carrito.
     */
    public void removerItem(Item item) throws ItemInexistenteException {
        if (!items.containsKey(item)) {
            throw new ItemInexistenteException("Error: No se puede eliminar '" + item.getNombre() + "' porque no está en el carrito.");
        }
        items.remove(item);
    }

    /**
     * Responsabilidad separada: Solo calcula el total.
     * @return El precio total del carrito.
     */
    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> entrada : items.entrySet()) {
            total += entrada.getKey().getPrecio() * entrada.getValue();
        }
        return total;
    }

    /**
     * Imprime el detalle del carrito usando el toString() del Item.
     */
    public void imprimirDetalle() {
        System.out.println(CABECERA);
        for (Map.Entry<Item, Integer> entrada : items.entrySet()) {
            System.out.println(entrada.getKey().toString() + " (Cantidad: " + entrada.getValue() + ")");
        }
        System.out.printf("Total: %s%.2f%n", MONEDA, calcularTotal());
        System.out.println("---------------------------------------");
    }
}