/**
 * Clase principal que ejecuta el programa. Totalmente separada de la lógica del Carrito.
 */
public class Main {
    public static void main(String[] args) {
        CarritoDeCompras carrito = new CarritoDeCompras();

        try {
            Item item1 = new Item("Camiseta", 20.99);
            Item item2 = new Item("Pantalones", 34.99);
            // Probando el setter con validación (si pones -5 aquí, saltará la excepción)
            Item item3 = new Item("Zapatillas", 50.00);

            // Agregando ítems con cantidades
            carrito.agregarItem(item1, 2);
            carrito.agregarItem(item2, 1);
            carrito.agregarItem(item3, 1);

            carrito.imprimirDetalle();

            // Probando remover un ítem que sí existe
            carrito.removerItem(item3);
            System.out.println("\nDespués de eliminar las zapatillas:");
            carrito.imprimirDetalle();

            // Probando la excepción de ítem inexistente
            Item itemFantasma = new Item("Gorra", 15.00);
            carrito.removerItem(itemFantasma);

        } catch (ItemInexistenteException | IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}