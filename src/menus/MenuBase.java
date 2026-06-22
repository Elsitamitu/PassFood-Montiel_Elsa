
package menus;
import PasFoodException.*;
import java.util.Scanner;
/**Clase Abstracta
 * sirve como base para todos los menus
 *del sistema Pas Food
 * Contiene el Scanner compartido y el 
 * metodo común para pausar la pantalla
 * @author Heidi
 */
public abstract class MenuBase {
    //El Scanner es protected y static para que todos los submenus 
    //usen el mismo objeto en memoria
    protected static Scanner teclado=new Scanner(System.in);
    protected String nombreMenu;
    //constructor que obliga a cada submenu a identificarse con un nombre

    public MenuBase(String nombreMenu) {
        this.nombreMenu = nombreMenu;
    }
    /**
     * Metodo comun que heredan todos los hijos
     * Contiene el bucle principal que controla el menu
     */
    public void mostrarMenu(){
        int opcion;
        do{
            System.out.println("\n------------"+nombreMenu+"------------");
            mostrarOpciones(); //llama a la opociones que definirá cada hijo
            System.out.print("Seleccione una opcion: ");
            try{
                String entrada=teclado.nextLine().trim();
                if(entrada.isEmpty()){
                    throw new DatoNumericoInvalidoException("La opcion no puede estar vacia");
                }
                opcion=Integer.parseInt(entrada);
            }catch(NumberFormatException e){
                System.out.println("\nError:La opcion ingresada debe ser un numero entero valido");
                opcion=-1;
            }catch (DatoNumericoInvalidoException e){
                System.out.println("\nError: "+e.getMessage());
                opcion=-1;
            }
            procesarOpcion(opcion);
        }while(opcion!=0);
    }
    public void volverAlMenu(){
        System.out.println("\nPresione ENTER para volver al Menu...");
        teclado.nextLine();
    }
   
    protected abstract void mostrarOpciones();
    protected abstract void procesarOpcion(int opcion);
}
