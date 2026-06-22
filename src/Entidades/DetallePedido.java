
package Entidades;
import java.time.LocalDateTime;
/**
 *Representa el desglose individual de un Producto dentro de un Pedido
 * Almacena la cantidad y calcula el Subtotal correspondiente
 * @author Heidi
 */
public class DetallePedido extends Base{
    //...Atributos...
    private int cantidad;
    private Double subtotal;
    private Producto producto;   //Relacion n:1 con Producto
    
    public DetallePedido(){
        super();
    }

    public DetallePedido(int cantidad, Double subtotal, Producto producto, Long id, boolean eliminado, LocalDateTime createdAt) {
        super(id, eliminado, createdAt);
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.producto = producto;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    /**
     * Modifica la cantidad del detalle y dispara el recálculo automatico
     * del subtotal si existe un producto asociado
     * @param cantidad Nueva cantidad física del ítem
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        if(this.producto!=null){
            this.subtotal=cantidad*this.producto.getPrecio();
        }
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
        if(producto!=null){
            this.calcularSubtotal();
        }
    }
    /**
     * Calcula el subtotal multiplicando la cantidad por el precio del producto
     * actualiza el atributo interno subtotal y devuelve el resultado
     * @return El subtotal calculado
     */
    public Double calcularSubtotal(){
        if(this.producto!=null){
            this.subtotal=this.cantidad*this.producto.getPrecio();
        }else{
            this.subtotal=0.0;
        }
        return this.subtotal;
    }
    @Override
    public String toString(){
        return String.format(" [%s] Detalle->%s x%d | Subtotal: $%.2f",this.getId(),this.producto!=null?this.producto.getNombre() :"Sin Producto",this.cantidad,this.subtotal);
    }
    
}
