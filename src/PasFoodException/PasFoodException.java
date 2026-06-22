
package PasFoodException;

/**
 *Hereda de RuntimeException
 * @author Heidi
 */
public class PasFoodException extends RuntimeException {
    public PasFoodException(String mensaje){
        super(mensaje);   //le pasa el mensaje de error a runtimeException
    }
    
    
}
