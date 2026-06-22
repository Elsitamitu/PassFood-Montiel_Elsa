
package menus;
import java.util.ArrayList;
import Entidades.*;
/**
 * 
 * @author Heidi
 */


public class MenuPrincipal extends MenuBase{
    //Atributos privados para guardar las listas de la "Base de datos" en memoria
    private ArrayList<Categoria> listaCategorias;
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Pedido> listaPedidos;
    
    public MenuPrincipal(ArrayList<Categoria>listaCategorias,ArrayList<Usuario>listaUsuarios,ArrayList<Producto>listaProductos,ArrayList<Pedido>listaPedidos){
        super("Menu Principal-Pas Food");
        this.listaCategorias=listaCategorias;
        this.listaUsuarios=listaUsuarios;
        this.listaProductos=listaProductos;
        this.listaPedidos=listaPedidos;
    }

    @Override
    protected void mostrarOpciones() {
        System.out.println("1.Gestion de Productos");
        System.out.println("2.Gestion de Categorias");
        System.out.println("3.Gestion de Pedidos");
        System.out.println("4.Gestion de Usuarios");
        System.out.println("0.Salir del Sistema");
    }

    @Override
    protected void procesarOpcion(int opcion) {
        switch(opcion){
            case 1:
                MenuProducto menuProducto=new MenuProducto(listaProductos,listaCategorias);
                menuProducto.mostrarMenu();
                break;
            case 2:
                MenuCategoria menuCategoria=new MenuCategoria(listaCategorias);
                menuCategoria.mostrarMenu();
                break;
            case 3:
                MenuPedido menuPedido=new MenuPedido(listaPedidos,listaProductos,listaUsuarios);
                menuPedido.mostrarMenu();
                break;
            case 4:
                MenuUsuario menuUsuario=new MenuUsuario(listaUsuarios);
                menuUsuario.mostrarMenu();
                break;
            case 0:
                System.out.println("Saliendo del Sistema...");
                break;
            default:
                System.out.println("Opcion incorrecta");
                break;
            
        }
        
        
    }
}
    
    
    

