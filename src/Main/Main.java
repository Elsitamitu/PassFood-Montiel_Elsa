
package Main;
import Entidades.*;
import Enums.Estado;
import Enums.FormaPago;
import Enums.Rol;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *Clase Principal que actúa como el orquestador del Programa
 * Se encarga de Instanciar los objetos en Memoria RAM, entrelazar las relaciones
 * y mostrar por consola el reporte final
 * @author Heidi
 */
public class Main {
    public static void main(String[]args){
        
        
        //----------------------------------------------------------------------
        // 1. Instanciacion de Categorias en Memoria
        //----------------------------------------------------------------------
        Categoria catHardware= new Categoria("Hardware","Componentes fisicos de PC",new java.util.ArrayList<>(),1L,false,LocalDateTime.now());
        Categoria catSoftware= new Categoria("Software","Licencias y programas",new java.util.ArrayList<>(),2L,false,LocalDateTime.now());
        Categoria catRedes= new Categoria("Redes","Equipos de conectividad",new java.util.ArrayList<>(),3L,false,LocalDateTime.now());
        //----------------------------------------------------------------------
        //Usuarios
        //----------------------------------------------------------------------
        Usuario usuario1=new Usuario("Ana","Martinez","ana.admin@mail.com","1165678998","adminPass",Rol.ADMIN);
        Usuario usuario2=new Usuario("Carlos","Gomez", "carlos.@mail.com","1123434567","userPass",Rol.USUARIO);
        //----------------------------------------------------------------------
        //2. Instanciacion de Productos en Memoria
        //----------------------------------------------------------------------
        Producto producto1=new Producto("Monitor 24''",180.0,"Led FullHD",15,"mon.jpg",true,101L,false,LocalDateTime.now());
        Producto producto2=new Producto("Teclado mecánico",45.0,"Switch Red",30,"tec.jpg",true,102L,false,LocalDateTime.now());
        catHardware.agregarProducto(producto1);
        catHardware.agregarProducto(producto2);
        Producto producto3=new Producto("Windows 11 Pro",120.0,"Licencia OEM",100,"win.jpg",true,103L,false,LocalDateTime.now());
        Producto producto4=new Producto("Antivirus Premium",40.0,"Suscripcion anual",50,"ant.jpg",true,104L,false,LocalDateTime.now());
        catSoftware.agregarProducto(producto3);
        catSoftware.agregarProducto(producto4);
        Producto producto5=new Producto("Router Cisco v3",250.0,"Dual Band",10,"router.jpg",true,105L,false,LocalDateTime.now());
        Producto producto6=new Producto("Switch 8 puertos",35.0,"Gigabit Ethernet",25,"switch.jpg",true,106L,false,LocalDateTime.now());
        catRedes.agregarProducto(producto5);
        catRedes.agregarProducto(producto6);
        //----------------------------------------------------------------------
        //3. Lista Contenedora Global
        //----------------------------------------------------------------------
        List<Pedido>todosLosPedidos=new ArrayList<>();
        //----------------------------------------------------------------------
        //4. Instanciacion de Pedidos y Detalles
        //----------------------------------------------------------------------
        //---Pedidos de Ana (ADMIN)---
        Pedido pedido1=new Pedido(LocalDateTime.now(),Estado.CONFIRMADO,0.0,FormaPago.TARJETA,usuario1,1L,false,LocalDateTime.now());
        pedido1.addDetallePedido(1,producto1.getPrecio(), producto1);
        pedido1.addDetallePedido(2,producto2.getPrecio(),producto2);
        pedido1.addDetallePedido(1,producto3.getPrecio(), producto3);
        usuario1.agregarPedido(pedido1);
        todosLosPedidos.add(pedido1);
        
        Pedido pedido2=new Pedido(LocalDateTime.now(),Estado.PENDIENTE,0.0,FormaPago.TRANSFERENCIA,usuario1,2L,false,LocalDateTime.now());
        pedido2.addDetallePedido(1,producto5.getPrecio(), producto5);
        pedido2.addDetallePedido(3,producto6.getPrecio(), producto6);
        pedido2.addDetallePedido(2,producto4.getPrecio(), producto4);
        usuario1.agregarPedido(pedido2);
        todosLosPedidos.add(pedido2);
        
        //---Pedidos de Carlos (Usuario)
        Pedido pedido3=new Pedido(LocalDateTime.now(),Estado.PENDIENTE,0.0,FormaPago.EFECTIVO,usuario2,3L,false,LocalDateTime.now());
        pedido3.addDetallePedido(2,producto1.getPrecio(), producto1);
        pedido3.addDetallePedido(1,producto4.getPrecio(), producto4);
        pedido3.addDetallePedido(5,producto2.getPrecio(), producto2);
        usuario2.agregarPedido(pedido3);
        todosLosPedidos.add(pedido3);
        Pedido pedido4=new Pedido(LocalDateTime.now(),Estado.CANCELADO,0.0,FormaPago.TARJETA,usuario2,4L,false,LocalDateTime.now());
        pedido4.addDetallePedido(1,producto3.getPrecio(), producto3);
        pedido4.addDetallePedido(1,producto5.getPrecio(), producto5);
        pedido4.addDetallePedido(10,producto6.getPrecio(), producto6);
        usuario2.agregarPedido(pedido4);
        todosLosPedidos.add(pedido4);
        
        //----------------------------------------------------------------------
        //5. Salida Por Consola
        //----------------------------------------------------------------------
        List<Usuario>listaUsuarios=List.of(usuario1,usuario2);
        for(Usuario usr:listaUsuarios){
            System.out.println("================================================");
            System.out.println(usr.toString());
            System.out.println("================================================");
            
            double totalAcumuladoUsuario=0.0;
            for(Pedido pedido:usr.getPedidos()){
                System.out.println(pedido.toString());
                for(DetallePedido detalle: pedido.getDetalles()){
                    System.out.println(detalle.toString());
                }
                System.out.format(" Total del Pedido: $%.2f\n",pedido.getTotal());
                System.out.println("----------------------------------------");
                    
                totalAcumuladoUsuario+=pedido.getTotal();
                
            }
            System.out.format("Total Acumulado del Usuario: $%.2f\n",totalAcumuladoUsuario);
            System.out.println("================================================\n");
            
        }   
        
    } 
}
