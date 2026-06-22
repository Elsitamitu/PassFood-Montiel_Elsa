
package PasFoodException;

/**
 *Se lanza cuando se intenta
 * violar las reglas de stock de un Producto
 * (por ej.:dejar el stock en negativo al vender o cargar)
 * @author Heidi
 */
public class StockInvalidoException extends PasFoodException{

    public StockInvalidoException(String mensaje) {
        super(mensaje);
    }
    
    
}
