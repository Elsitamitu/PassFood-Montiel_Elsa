
package menus;
import java.util.ArrayList;
import Entidades.Categoria;
import PasFoodException.*;

/**Submenu encargado del CRUD
 *de Categorias
 * @author Heidi
 */
public class MenuCategoria extends MenuBase{   //Atributo privado para manejar la lista que viene desde el Main
    private ArrayList<Categoria>listaCategorias;
    //Constructor: Recibe la lista compartida
    public MenuCategoria(ArrayList<Categoria>listaCategorias){
        super("Gestion de Categorias");
        this.listaCategorias=listaCategorias;
    }
    
    //Métodos del CRUD
    private void listarCategorias(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("-------------Listado de Categorias---------------");
        try{
            if(listaCategorias==null || listaCategorias.isEmpty()){
                throw new EntidadNoEncontradaException("No hay Categorias registradas en el sistema");
            }
            boolean hayActivas=false;
            for(Categoria categoria:listaCategorias){
               if(!categoria.isEliminado()){
                 System.out.println(categoria);
                 hayActivas=true;                                                                                                          
                }
            }
            if(!hayActivas){
                throw new EntidadNoEncontradaException("No hay categorias activas para mostrar");
            }
            System.out.println("-------------------------------------------------");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
        
    }
    private void crearCategoria(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("--------------Crear Nueva Categoria--------------");
        try{
            System.out.print("Ingrese el nombre de la categoria: ");
            String nombre=teclado.nextLine().trim();
            if(nombre.isEmpty()){
                throw new CampoObligatorioVacioException("El nombre de la categoria es obligatorio");
            }
            System.out.print("Ingrese la descripcion: ");
            String descripcion=teclado.nextLine().trim();
            //Autodeneracion del ID incremental
            long nuevoId=1;
            if(!listaCategorias.isEmpty()){
                //busca el ID del último elemento de la lista y le suma 1
                nuevoId=listaCategorias.get(listaCategorias.size()-1).getId()+1;   
            }
            //Crea la entidad pasándole los parámetros en orden
            Categoria nuevaCategoria=new Categoria(nombre,descripcion,new ArrayList<>(),nuevoId,false,java.time.LocalDateTime.now());
            listaCategorias.add(nuevaCategoria);
            System.out.println("\nCategoria '"+nombre+ "' creada con éxito con el ID: "+nuevoId+ "!");
            
        }catch(CampoObligatorioVacioException e){
            System.out.println("\n Error de Validacion: "+e.getMessage());
        }
    }
    private void modificarCategoria(){ 
        System.out.println("\n-----------------------------------------------");
        System.out.println("---------------Modificar Categoria---------------");
        System.out.println("\n---Categorias Registradas---");
        
        try{
            if(listaCategorias==null || listaCategorias.isEmpty()){
                throw new EntidadNoEncontradaException("No se encontraron categorias en el Sistema");    
            }
            System.out.println("\n---Categorias Registradas---");
            for(Categoria categoria:listaCategorias){
                if(!categoria.isEliminado()){
                    System.out.println("ID: "+categoria.getId()+" -Nombre: "+categoria.getNombre());
                }   
            }
            System.out.println("---------------------------------------------");
            System.out.print("\nIngrese el Id de la Categoría a modificar: ");
            long idBuscar=Long.parseLong(teclado.nextLine());
            Categoria categoriaEncontrada=null;
            for(Categoria categoria:listaCategorias){
                if(categoria.getId()==idBuscar && !categoria.isEliminado()){
                    categoriaEncontrada=categoria;
                    break;
                }
            }
            if(categoriaEncontrada==null){
                throw new EntidadNoEncontradaException("No se encontró ninguna Categoria activa con el Id "+idBuscar);
            }
            System.out.println("Categoría seleccionada: "+categoriaEncontrada.getNombre()+ "'): ");
            System.out.print("Ingrese el nuevo Nombre para esta categoria: ");
            String nuevoNombre=teclado.nextLine().trim();
            System.out.print("Ingrese la nueva descripcion (Deje vacio para mantener '"+categoriaEncontrada.getDescripcion()+"'): ");
            String nuevaDescripcion=teclado.nextLine().trim();
            //Modifica usando los setters si el usuario escribió algo
            if(!nuevoNombre.isEmpty()){
                categoriaEncontrada.setNombre(nuevoNombre);
            }
            
            if(!nuevaDescripcion.isEmpty()){
                categoriaEncontrada.setDescripcion(nuevaDescripcion);
            }
            System.out.println("\n¡Categoría modificada con éxito!");
        }catch(NumberFormatException e){
            System.out.println("\nError: el Id debe ser un número entero");
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError de Sistema: "+e.getMessage());
        }
    }
    private void eliminarCategoria(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("--------------Eliminar Categoria-----------------");
        if(listaCategorias.isEmpty()){
            throw new EntidadNoEncontradaException("No hay Categorias en el Sistema");
        }
        try{
            System.out.println("Categorias disponibles para eliminar:");
            for(Categoria categoria:listaCategorias){
               if(!categoria.isEliminado()){
                System.out.println(" [ID: "+categoria.getId()+"] - "+categoria.getNombre());
               }
            } 
            System.out.println("------------------------------------------------");
            System.out.print("\nIngrese el Id de la Categoria a eliminar: ");
            long idBuscar=Long.parseLong(teclado.nextLine());
            Categoria categoriaEncontrada=null;
            for(Categoria categoria:listaCategorias){
                if(categoria.getId()==idBuscar &&!categoria.isEliminado()){
                    categoriaEncontrada=categoria;
                    break;
                }
            }
            if(categoriaEncontrada==null){
                throw new EntidadNoEncontradaException("No se pudo eliminar: Id"+idBuscar+" no encontrado o ya eliminado");
            }
            System.out.print("Esta seguro que desea eliminar la cetegoria?(S/N): ");
            String confirmacion=teclado.nextLine();
            if(confirmacion.trim().equalsIgnoreCase("S")){
                categoriaEncontrada.setEliminado(true);
                System.out.println("\n¡La Categoria '"+categoriaEncontrada.getNombre()+ "'fue dada de baja del sistema de forma lógica!");
            }else{
                System.out.println("\nOperacion cancelada");
            }
            volverAlMenu();   
        }catch(NumberFormatException e){
            System.out.println("\nError: El Id debe ser un número entero");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError de Sistema: "+e.getMessage());
            volverAlMenu();
        }
    }

    @Override
    protected void mostrarOpciones() {
        System.out.println("1.Listar Categorias");
        System.out.println("2.Crear Categorias");
        System.out.println("3.Modificar Categorias");
        System.out.println("4.Eliminar Categoria");
        System.out.println("0.Volver al Menu Principal");
    }

    @Override
    protected void procesarOpcion(int opcion) {
        switch(opcion){
            case 1:
                listarCategorias();
                break;
            case 2:
                crearCategoria();
                break;
            case 3:
                modificarCategoria();
                break;
            case 4:
                eliminarCategoria();
                break;
            case 0:
                System.out.println("Saliendo del menu Categorias...");
                break;
            default:
                System.out.println("Opcion no válida.Intente nuevamente");
                break;
        }
    }
}
