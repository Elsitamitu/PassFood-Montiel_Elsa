
package Entidades;
import java.time.LocalDateTime;
/**
 *Clase Abstracta que sirve como modelo base
 * proveyendo atributos
 * @author Heidi
 */
public abstract class Base {
    protected Long id;
    protected boolean eliminado;
    protected LocalDateTime createdAt;
    
    public Base(){
        this.createdAt=LocalDateTime.now();
    }

    public Base(Long id, boolean eliminado, LocalDateTime createdAt) {
        this.id = id;
        this.eliminado = eliminado;
        this.createdAt = createdAt;
    }
     /**
     * Sobreescribe el método toString para aportar los datos de auditoría base
     * @return String formateado con la informacion común de la entidad
     */
    @Override
    public abstract String toString();
    
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public boolean isEliminado(){
        return eliminado;
    }
    public void setEliminado(boolean eliminado){
        this.eliminado=eliminado;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }
   
       
}
    
