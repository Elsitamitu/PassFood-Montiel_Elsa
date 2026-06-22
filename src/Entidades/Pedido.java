
package Entidades;
import Entidades.DetallePedido;
import Entidades.Usuario;
import Enums.Estado;
import Enums.FormaPago;
import Interfaces.Calculable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
/**
 *Clase Principal del Modelo de Negocio
 * que agrupa los Detalles de Compra,
 * gestiona el Estado, la Forma de Pago y calcula el Total General.
 * Implementa la Interfaz {@link Calculable}.
 * @author Heidi
 */
public class Pedido extends Base implements Calculable {
    //...Atributos y Constructores...
    private LocalDateTime fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;
    private List<DetallePedido> detalles=new ArrayList<>(); //Composicion 1:n
    private Usuario usuario;  //Relacion 1:n desde Usuario
    
    public Pedido(){
        super();
        this.total=0.0;
    }

    public Pedido(LocalDateTime fecha, Estado estado, Double total, FormaPago formaPago, Usuario usuario, Long id, boolean eliminado, LocalDateTime createdAt) {
        super(id, eliminado, createdAt);
        this.fecha = fecha;
        this.estado = estado;
        this.total = 0.0;
        this.formaPago = formaPago;
        this.usuario = usuario;
    }
     public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public List<DetallePedido> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    /**
     * Calcula el Total del Pedido sumando de forma iterativa
     * los subtotales de cada uno de sus Detalles.
     */

    @Override
    public void calcularTotal(){
        Double totalAcumulado=0.0;
        for(DetallePedido detalle:this.detalles){
            if(detalle.getProducto()!=null){
                totalAcumulado+=detalle.calcularSubtotal();
            }
        }
        this.total=totalAcumulado;
    }    
    /**
     * Crea un nuevo DetallePedido, inicializa su Subtotal y lo añade a la Lista,
     * disparando el recálculo automático del Total del Pedido
     * *@param cantidad Unidades solicitadas
     * @param precioUnitario Precio unitario del preoducto al momento de la compra
     * @param producto Instancia del producto solicitado
     */
    
    public void addDetallePedido(int cantidad,Double precioUnitario,Producto producto){
        DetallePedido nuevoDetalle=new DetallePedido();
        //Id incremental simulado en Memoria para el Detalle
        nuevoDetalle.setId((long)(detalles.size()+1));
        //Primero se asigna cantidad y luego producto
        nuevoDetalle.setCantidad(cantidad);
        nuevoDetalle.setProducto(producto);
        //El setter de Cantidad aprovecha el Precio y Calcula el Subtotal internamente
        nuevoDetalle.calcularSubtotal();
        nuevoDetalle.setCreatedAt(LocalDateTime.now());
        nuevoDetalle.setEliminado(false);
        
        this.detalles.add(nuevoDetalle);
        this.calcularTotal();
    }
    //Retorna el DetallePedido cuyo producto coincida por Id
    /**
     * Busca en la Lista un DetallePedido cuyo producto coincida con el ID provisto
     * @param producto Objeto Producto con el ID a buscar
     * @return El DetallePedido encontrado, o null si no existe
     */
    public DetallePedido finDetallePedidobyProducto(Producto producto){
        
        if(producto==null)return null;
        for(DetallePedido detalle:detalles){
            if(detalle.getProducto()!=null&&detalle.getProducto().getId().equals(producto.getId())){
                return detalle;
            }
        }
        return null;
    }
    /**
     * Elimina de la Lista el DetallePedido vinculado al Producto ingresado
     * y actualiza el total del Pedido
     * *@param producto Objeto Producto que se desea remover de los detalles
     */
    public void deleteDetallePedidobyProducto(Producto producto){
        DetallePedido aEliminar=finDetallePedidobyProducto(producto);
        if(aEliminar!=null){
            this.detalles.remove(aEliminar);
            calcularTotal();
        }
    }
    @Override
    public String toString(){
        this.calcularTotal();
        String texto=String.format("Pedido: %d | Estado: %s | FormaPago: %s | Fecha: %s | Total: $%.2f",this.id,this.estado,this.formaPago,this.fecha.toString(),this.total);
        texto+="\n[Detalle de Productos]";
        for(DetallePedido detallePedido:this.detalles){
            texto+="\n  ."+detallePedido.getProducto().getNombre()+" (x"+ detallePedido.getCantidad()+")"+" Subtotal: $"+detallePedido.calcularSubtotal();
            
            
        }
        return texto;
    }
    
}

   