
package Entidades;
import java.time.LocalDateTime;
/**
 *Entidad que representa un artículo comercializable en el sistema
 * Hereda atributos de la Clase Base
 * @author Heidi
 */
public class Producto extends Base {
    private static Long contadorId=0L;
    private String nombre;
    private Double precio;
    private String descripcion;
    private int stock;
    private String imagen;
    private boolean disponible;
    private Categoria categoria;
    
    public Producto(){
        super();
    }

    public Producto(String nombre, Double precio, String descripcion, int stock, String imagen, boolean disponible, Long id, boolean eliminado, LocalDateTime createdAt) {
        super(id, eliminado, createdAt);
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.stock = stock;
        this.imagen = imagen;
        this.disponible = disponible;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Categoria getCategoria(){
        return this.categoria;
    }
    public void setCategoria(Categoria categoria){
        this.categoria=categoria;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    
    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
    public static long getContadorId(){
        return contadorId;
    }
    public static void setContadorId(Long nuevoValor){
        contadorId=nuevoValor;
    }
    @Override
    public String toString(){
        //Uso de super.toString() para traer los atributos de la clase Base
        String nombreCat=(this.categoria!=null)?this.categoria.getNombre() : "Sin Categoria";
        return String.format("%s->Producto: %s |Categoria: %s | Precio: $%.2f | Stock: %d | Disponible: %b",this.getId(),this.nombre,nombreCat,this.precio,this.stock,this.disponible);
    }
   
}
