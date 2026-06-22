
package PasFoodException;

/**
 *Se lanza cuando se busca un elemento
 * por ID(Categoria,producto,Usuario)
 * y no se encuentra en las colecciones en memoria
 * @author Heidi
 */
public class EntidadNoEncontradaException extends PasFoodException{

    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
    
    
}
