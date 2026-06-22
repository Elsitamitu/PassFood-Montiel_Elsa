
package Main;
import Entidades.*;
import menus.*;
import java.util.*;

/**
 *Clase para ejecutar el Sistema
 * interactivo de menus
 * @author Heidi
 */
public class MainMenus {
    public static void main(String[]args){
        ArrayList<Usuario>listaUsuarios=new ArrayList<>();
        ArrayList<Producto>listaProductos=new ArrayList<>();
        ArrayList<Categoria>listaCategorias=new ArrayList<>();
        ArrayList<Pedido>listaPedidos=new ArrayList<>();
        System.out.println("Cargando componentes del Sistema...");
        //Pasa el control al MenuPrincipal
        MenuPrincipal menuPrincipal=new MenuPrincipal(listaCategorias,listaUsuarios,listaProductos,listaPedidos);
        //Arranca el bucle heredado de MenuBase que maneja el switch general
        menuPrincipal.mostrarMenu();
    }
}