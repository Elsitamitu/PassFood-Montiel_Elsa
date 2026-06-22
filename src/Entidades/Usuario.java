
package Entidades;
import java.util.List;
import java.util.ArrayList;
import Enums.Rol;
/**
 *Representa a un usuario del sistema asociado a los pedidos
 * no hereda de la Clase Base segun el diagrama
 * @author Heidi
 */
public class Usuario extends Base{
    //...atributos y constructores...
    private String nombre;
    private String apellido;
    private String mail;
    private String celular;
    private String contraseña;
    private Rol rol;
    private List<Pedido> pedidos=new ArrayList<>();

    public Usuario(String nombre, String apellido, String mail, String celular, String contraseña, Rol rol) {
        super();
        this.nombre = nombre;
        this.apellido = apellido;
        this.mail = mail;
        this.celular = celular;
        this.contraseña = contraseña;
        this.rol = rol;
    }
    /**
     * Genera una cadena de texto formateada con los datos del usuario
     * @return String con el reporte del usuario
     */
    @Override
    public String toString(){
        String texto=String.format("Id: %d | Usuario: %s | Mail: %s | Rol: %s",this.getId(), this.nombre,this.mail,this.rol);
        if(this.rol!=Rol.ADMIN){
            texto+="|Cant.Pedidos: "+this.pedidos.size();
        }
        return texto;
        //return String.format("Usuario: %s %s | Mail: %s | Celular:%s | Rol: %s | Cant.Pedidos: %d",this.nombre,this.apellido,this.mail,this.celular,this.rol,this.pedidos.size());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
    

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }
    

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
    /**
     * Añade un pedido a la Lista del Usuario 
     * @param pedido Instancia del Pedido a asociar
     */
    public void agregarPedido(Pedido pedido){
        if(this.pedidos==null){
            this.pedidos=new java.util.ArrayList<>();
        }
        this.pedidos.add(pedido);
    }
    public List<Pedido>getPedidos(){
        return this.pedidos;
    }
    public void setPedidos(List<Pedido>pedidos){
        this.pedidos=pedidos;
    }
    
}
