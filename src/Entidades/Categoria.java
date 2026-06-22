
package Entidades;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *Representa la clasificacion a la que pertenecen los productos
 * Mantiene una Relacion de Agregacion con la lista de Productos asociados
 * Permitiendo agruparlos según su tipo
 * @author Heidi
 */
public class Categoria extends Base{
    private String nombre;
    private String descripcion;
    private List<Producto>productos=new ArrayList<>();  //Agregacion 1:n
    
    /**
     * Constructor por defecto de la clase Categoria
     * Inicializa una nueva instancia de categoria con sus valores por defecto
     * genera una lista de productos vacia pero lista para ser utilizada
     */
    public Categoria(){
        super();
    }
    /**
     * constructor parametrizado para crear una instancia completa de categoria
     * @param nombre nombre identificatorio de la categoria
     * @param descripcion Una breve descripcion sobre el tipo de producto que agrupa
     * @param productos Lista de productos asociados que se agrega a esta categoria
     * @param id Identificador unico
     * @param eliminado Estado logico de baja de la entidad
     * @param createdAt Fecha y hora
     */

    public Categoria(String nombre, String descripcion, List<Producto> productos, Long id, boolean eliminado, LocalDateTime createdAt) {
        super(id, eliminado, createdAt);
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.productos = (productos!=null)? productos:new ArrayList<>();
    }
    
    
    @Override
    public String toString(){
        return String.format("%s->Categoria: %s | Descripcion: %s | Cantidad Productos: %d",this.getId(),this.nombre,this.descripcion,this.productos.size());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
    /**
     * Añade un producto a la lista de productos asociados a esa categoria
     * y establece de forma bidireccional la relacion en el producto
     * @param producto Instancia del producto a incorporar
     */
    public void agregarProducto(Producto producto){
        if(this.productos!=null){
           this.productos.add(producto);
        producto.setCategoria(this);
        }   
    }
    
}
