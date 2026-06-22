
package PasFoodException;

/**
 *Cubre: criterio de aceptación
 * (Nombre y descripción obligatorios en Categoría)
 * @author Heidi
 */
public class CampoObligatorioVacioException extends PasFoodException{
    public CampoObligatorioVacioException(String mensaje){
        super(mensaje);
    }
    
}
