/**
 * Excepción personalizada para cuando se intenta eliminar un ítem que no está en el carrito.
 */
public class ItemInexistenteException extends Exception {
    public ItemInexistenteException(String mensaje) {
        super(mensaje);
    }
}