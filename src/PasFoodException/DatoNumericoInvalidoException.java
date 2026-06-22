
package PasFoodException;

/**
 *Reglas mínimas de Producto(precio/stock<0)
 * y DetallePedido(cantidad <=0)
 * @author Heidi
 */
public class DatoNumericoInvalidoException extends PasFoodException{
    public DatoNumericoInvalidoException(String mensaje){
        super(mensaje);
    }
    
}
