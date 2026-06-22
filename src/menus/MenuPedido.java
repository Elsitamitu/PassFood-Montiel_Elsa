
package menus;
import PasFoodException.*;
import Entidades.Usuario;
import Entidades.Pedido;
import Entidades.Producto;
import Enums.FormaPago;
import Enums.Estado;
import Enums.Rol;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Heidi
 */
public class MenuPedido extends MenuBase{
    private ArrayList<Pedido>listaPedidos;
    private ArrayList<Producto>listaProductos;
    private ArrayList<Usuario>listaUsuarios;
    private Scanner sn;

    public MenuPedido(ArrayList<Pedido> listaPedidos, ArrayList<Producto> listaProductos,ArrayList<Usuario>listaUsuarios) {
        super("Gestion de Pedidos");
        this.listaPedidos = listaPedidos;
        this.listaProductos = listaProductos;
        this.listaUsuarios = listaUsuarios;
        this.sn=new Scanner(System.in);
    }
    @Override
    protected void mostrarOpciones(){
            System.out.println("1. Crear Nuevo Pedido");
            System.out.println("2. Listar todos los Pedidos");
            System.out.println("3. Cambiar estado de un Pedido");
            System.out.println("0. Volver al Menu Principal");
    }
    @Override
    protected void procesarOpcion(int opcion){
        switch(opcion){
            case 1:
                crearPedido();
                break;
            case 2:
                listarPedidos();
                break;
            case 3:
                actualizarPedido();
                break;
            case 0:
                System.out.println("Volviendo al Menu Principal...");
                break;
            default:
                System.out.println("Opcion incorrecta");
        }
    }
    private void crearPedido(){
        System.out.println("---Resgistrar un nuevo Pedido---");
        try{
        if(listaProductos==null || listaProductos.isEmpty()){
            throw new EntidadNoEncontradaException("No se pueden crear pedidos porque aun no hay productos registrados");
        } 
        boolean hayUsuariosClientes=false;
        for(Usuario usuario:listaUsuarios){
            if(usuario.getRol()!=Rol.ADMIN){
                hayUsuariosClientes=true;
                break;
            }
        }
        if(!hayUsuariosClientes){
           throw new EntidadNoEncontradaException("No se pueden crear Pedidos porque no hay Usuarios registrados"); 
        }
        System.out.println("\nSeleccione el cliente para el pedido");
        for(Usuario usuario:listaUsuarios){
            if(usuario.getRol()!=Rol.ADMIN){
                System.out.println("Id: "+usuario.getId()+" | [Mail: "+usuario.getMail()+"] - "+usuario.getNombre());
            }   
        }
        System.out.println("-------------------------------------------------");
        System.out.print("Ingrese el Id del usuario: ");
        long idBuscar=Long.parseLong(sn.nextLine().trim());
        Usuario usuarioEncontrado=null;
        for(Usuario usuario:listaUsuarios){
            if(usuario.getId()!=null&&usuario.getId().longValue()==idBuscar&& usuario.getRol() !=Rol.ADMIN){
                usuarioEncontrado=usuario;
                break;
            }   
        }
        if(usuarioEncontrado==null){
            throw new EntidadNoEncontradaException("No se encontro ningun usuario activo con ese ID: "+idBuscar);
        }
        
        System.out.println("\n---Nuevo Pedido---");
        FormaPago pagoSeleccionado=null;
        while(pagoSeleccionado==null){
            System.out.println("\n---Seleccione la forma de pago---");
            System.out.println("1.Efectivo");
            System.out.println("2.Tarjeta");
            System.out.println("3.transferencia");
            System.out.print("Opcion: ");
            int opcionPago=sn.nextInt();
            sn.nextLine();
            switch(opcionPago){
                case 1:
                    pagoSeleccionado=FormaPago.EFECTIVO;
                    break;
                case 2:
                    pagoSeleccionado=FormaPago.TARJETA;
                    break;
                case 3:
                    pagoSeleccionado=FormaPago.TRANSFERENCIA;
                    break;
                default:
                    System.out.println("Opcion invalida");       
            }
        }
        Pedido nuevoPedido=new Pedido();
        nuevoPedido.setFecha(java.time.LocalDateTime.now());
        nuevoPedido.setEstado(Estado.PENDIENTE);
        nuevoPedido.setFormaPago(pagoSeleccionado);
        nuevoPedido.setId(Long.valueOf(listaPedidos.size()+1));
        String continuar="S";
        while(continuar.equalsIgnoreCase("S")){
            System.out.println("\n---Productos Disponibles---");
            for(Producto producto:listaProductos){
                if(!producto.isEliminado()){
                System.out.println("ID: "+producto.getId()+" | "+producto.getNombre()+" | $"+producto.getPrecio());
                }    
            }
            System.out.print("\nIngrese el Id del producto que desea agregar: ");
            int idProducto=Integer.parseInt(sn.nextLine());
            Producto productoEncontrado=null;
            for(Producto producto:listaProductos){
                if(producto.getId()==idProducto&&!producto.isEliminado()){
                    productoEncontrado=producto;
                    break;
                }
            } 
            if(productoEncontrado==null){
                throw new EntidadNoEncontradaException("El Id de producto ingresado no existe o no esta activo");
            }
            System.out.print("Ingrese la cantidad para "+productoEncontrado.getNombre()+": ");
            int cantidad=Integer.parseInt(sn.nextLine());
            if(cantidad>productoEncontrado.getStock()){
               throw new StockInvalidoException("No hay stock suficiente.Stock disponible: "+productoEncontrado.getStock()); 
            }
            nuevoPedido.addDetallePedido(cantidad,productoEncontrado.getPrecio(),productoEncontrado);
            System.out.print("\nDesea agregar otro producto(S/N): ");
            continuar=sn.nextLine(); 
        }
        listaPedidos.add(nuevoPedido);
        System.out.println("Producto agregado con exito!!");
        volverAlMenu();
        
        }catch(NumberFormatException e){
            System.out.println("\nError: El dato ingresado debe ser un entero valido");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }catch(StockInvalidoException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }
   
    private void listarPedidos(){
        System.out.println("---Lista de Pedidos---");
        try{
        if(listaPedidos==null || listaPedidos.isEmpty()){
            throw new EntidadNoEncontradaException("No hay pedidos registrados en el Sistema");
        } 
        for(Pedido pedido:listaPedidos){
            System.out.println("\n-------------------------------------------");
            System.out.println(pedido);
        }
        volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }
    private void actualizarPedido(){
        System.out.println("\n---Modificar un Pedido---");
        try{
        if(listaPedidos==null || listaPedidos.isEmpty()){
          throw new EntidadNoEncontradaException("No hay pedidos registrados en el Sistema");  
        }
        System.out.println("Pedidos disponibles en el sistema");
        for(Pedido pedido:listaPedidos){
            System.out.println(pedido);
        }
        System.out.println("--------------------------------------------------");
        System.out.print("Ingrese el Id del pedido que desea modificar: ");
        long idBuscado=Long.parseLong(sn.nextLine());
        Pedido pedidoEncontrado=null;
        for(Pedido pedido:listaPedidos){
            if(pedido.getId()!=null && pedido.getId().longValue()==idBuscado){
                 pedidoEncontrado=pedido;
                 break;
            }
        }
        if(pedidoEncontrado==null){
            throw new EntidadNoEncontradaException("No se pudo modificar el Id de pedido "+idBuscado+" no existe");
        }
        System.out.println("\nQue dato desa modificar del pedido #"+pedidoEncontrado.getId()+"?");
        System.out.println("1.Cambiar Estado");
        System.out.println("2.Cambiar Forma de Pago");
        System.out.print("Opcion: ");
        int subOpcion=Integer.parseInt(sn.nextLine());
        if(subOpcion==1){
        System.out.println("Pedido encontrado.Estado actual: "+pedidoEncontrado.getEstado());
        System.out.println("\nSeleccione un nuevo estado:");
        System.out.println("1.PENDIENTE");
        System.out.println("2.TERMINADO");
        System.out.println("3.CONFIRMADO");
        System.out.println("4.CANCELADO");
        System.out.print("Opcion: ");
        int opcionEstado=Integer.parseInt(sn.nextLine());
        switch(opcionEstado){
            case 1:
                pedidoEncontrado.setEstado(Estado.PENDIENTE);
                System.out.println("Estado actualizado a PENDIENTE");
                break;
            case 2:
                pedidoEncontrado.setEstado(Estado.TERMINADO);
                this.listaPedidos.remove(pedidoEncontrado);
                System.out.println("Estado actualizado a TERMINADO y removido de la lista activa!");
                break;
            case 3:
                pedidoEncontrado.setEstado(Estado.CONFIRMADO);
                System.out.println("Estado actualizado a CONFIRMADO");
                break;
            case 4:
                pedidoEncontrado.setEstado(Estado.CANCELADO);
                this.listaPedidos.remove(pedidoEncontrado);
                System.out.println("Estado actualizado a CANCELADO y removido de la lista activos!");
                break;
            default:
                System.out.println("Opcion invalida.No se realizaron cambios");    
        } 
        }else if(subOpcion==2){
            System.out.println("\nSeleccione una nueva forma de pago");
            System.out.println("1.EFECTIVO");
            System.out.println("2.TARJETA");
            System.out.println("3.TRANSFERENCIA");
            System.out.print("Opcion: ");
            int opcionPago=Integer.parseInt(sn.nextLine());
            switch(opcionPago){
                case 1:
                    pedidoEncontrado.setFormaPago(FormaPago.EFECTIVO);
                    System.out.println("Forma de pago actualizada a EFECTIVO");
                    break;
                case 2:
                    pedidoEncontrado.setFormaPago(FormaPago.TARJETA);
                    System.out.println("Forma de pago actualizada a TARJETA");
                    break;
                case 3:
                    pedidoEncontrado.setFormaPago(FormaPago.TRANSFERENCIA);
                    System.out.println("Forma de pago actualizada a TRANSFERENCIA");
                    break;
                default:
                    System.out.println("Opcion invalida.No se realizaron cambios");
            }
            
        }
        volverAlMenu();
        }catch(NumberFormatException e){
            System.out.println("\nError: El dato ingresado debe ser un numero válido");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }   
}
