
package PasFoodException;

/**
 *Cubre: no permite borrar categoría
 * si tiene productos
 * O Pedido sin Usuario
 * @author Heidi
 */
public class ReglaNegocioVioladaException extends PasFoodException{

    public ReglaNegocioVioladaException(String mensaje) {
        super(mensaje);
    }
    
    
}
