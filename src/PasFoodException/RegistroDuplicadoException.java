
package PasFoodException;

/**
 *Cubre:regla mínima de Usuario
 * (el mail debe ser único recorriendo la colección)
 * @author Heidi
 */
public class RegistroDuplicadoException extends PasFoodException{

    public RegistroDuplicadoException(String mensaje) {
        super(mensaje);
    }
    
}
