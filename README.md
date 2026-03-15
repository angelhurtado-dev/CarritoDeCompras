Este repositorio contiene la solución a la práctica de refactorización en Java. Se ha partido de un código base acoplado y se han aplicado principios de diseño limpio.

## Mejoras aplicadas:
1. **Entidades Propias:** El `Main` y el `CarritoDeCompras` ahora son clases totalmente independientes.
2. **Separación de Responsabilidades:** El cálculo del total se ha extraído a su propio método `calcularTotal()`.
3. **Encapsulamiento:** Se han añadido *Getters* y *Setters* en la clase `Item`. Se previene la asignación de precios negativos o absurdamente altos (lanzando `IllegalArgumentException`).
4. **Manejo de Excepciones:** Se ha creado `ItemInexistenteException` para gestionar los intentos de borrado de productos que no están en la lista.
5. **Constantes:** Los símbolos de moneda, límites de precio y cabeceras se definen como `static final`.
6. **Delegación de impresión:** La clase `Item` ahora sobrescribe el método `toString()` para gestionar su propia forma de imprimirse.
7. **Escalabilidad y Cantidades:** Se ha sustituido el `ArrayList` original por un `HashMap<Item, Integer>`. Esto mejora el rendimiento de búsqueda a O(1) y soluciona el requisito de almacenar la cantidad comprada de cada producto de forma eficiente.
8. **Documentación:** El código incluye comentarios en formato Javadoc.