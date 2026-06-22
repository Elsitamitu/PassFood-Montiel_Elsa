
package menus;
import menus.MenuBase;
import Entidades.Categoria;
import Entidades.Producto;
import PasFoodException.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
/**
 *Gestion interactiva de Productos
 * @author Heidi
 */
public class MenuProducto extends MenuBase{
    private ArrayList<Producto> listaProductos;
    private ArrayList<Categoria>listaCategorias;
    public MenuProducto(ArrayList<Producto>listaProductos,ArrayList<Categoria>listaCategorias){
        super("Gestion de Productos");
        this.listaProductos=listaProductos;
        this.listaCategorias=listaCategorias;
    }
    private void listarProductos(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("Lista de Productos");
        try{
           if(listaProductos==null||listaProductos.isEmpty()){
           throw new EntidadNoEncontradaException("No hay productos registrados en el Sistema");   
           } 
           for(Producto producto:listaProductos){
               if(!producto.isEliminado()){
                System.out.println("--------------------------------------------");
                System.out.println(producto); 
                }
            }
            System.out.println("------------------------------------------------");
            volverAlMenu();
           
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }   
    }
    private void crearProducto(){
       System.out.println("\n------------------------------------------------");
       System.out.println("Registrar Nuevo Producto");
       try{
           if(listaCategorias==null || listaCategorias.isEmpty()){
           throw new EntidadNoEncontradaException("No se puede crear productos porque aun no hay categorias");
           }
           System.out.print("Ingrese el nombre del Producto: ");
           String nombre=teclado.nextLine().trim();
           
           if(nombre.isEmpty()){
               throw new CampoObligatorioVacioException("El nombre del producto es obligatorio");
           }
           System.out.print("Ingrese el precio del Producto: ");
           double precio=Double.parseDouble(teclado.nextLine());
           System.out.print("Ingrese la descripcion del Producto: ");
           String descripcion=teclado.nextLine();
           System.out.print("Ingrese el stock inicial del Producto: ");
           int stock=Integer.parseInt(teclado.nextLine());
           System.out.print("Ingrese la URL de la imagen: ");
           String imagen=teclado.nextLine();
           boolean disponible=true;
           //Seleccion de Categoria
           System.out.println("\n----------Categorias Disponibles--------------- ");
           for(int i=0;i<listaCategorias.size();i++){
               System.out.println((i+1)+"."+listaCategorias.get(i).getNombre());
            }
           System.out.print("Ingrese el número de categoría para el producto ingresado: ");
           int indiceCategoria=Integer.parseInt(teclado.nextLine())-1;
           if(indiceCategoria<0 || indiceCategoria>=listaCategorias.size()){
               throw new EntidadNoEncontradaException("La categoria seleccionada no existe");
           }
           Categoria categoriaSeleccionada=listaCategorias.get(indiceCategoria);
           Producto nuevoProducto=new Producto(nombre,precio,descripcion,stock,imagen,true,categoriaSeleccionada.getId(),false,java.time.LocalDateTime.now());
           nuevoProducto.setCategoria(categoriaSeleccionada);
           long idProducto=listaProductos.size()+1;
           nuevoProducto.setId(idProducto);
           listaProductos.add(nuevoProducto);
           System.out.println("\nProducto registrado con éxito !!");
           volverAlMenu();    
    }catch(NumberFormatException e){
        System.out.println("\nError: El precio y el stock deben ser valores numericos validos");
        volverAlMenu();
    }catch(EntidadNoEncontradaException e){
        System.out.println("\nError: "+e.getMessage());
        volverAlMenu();
    }catch(CampoObligatorioVacioException e){
        System.out.println("\nError: "+e.getMessage());
        volverAlMenu();
    }
}
    private void modificarProducto(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("Modificar Producto");
        try{
        if(listaProductos==null || listaProductos.isEmpty()){
            throw new EntidadNoEncontradaException("No hay productos registrados para mofificar");
        }
        System.out.println("\n---Productos Disponibles---");
        for(Producto producto:listaProductos){
            if(!producto.isEliminado()){
                System.out.println("ID: "+producto.getId()+" -Nombre: "+producto.getNombre());
            }
        }
        System.out.println("-------------------------------------------------");
        System.out.print("Ingrese el Id del Producto: ");
        Long idBuscado=Long.parseLong(teclado.nextLine());
        Producto productoEncontrado=null;
        for(Producto producto:listaProductos){
            if(producto.getId().equals(idBuscado)&&!producto.isEliminado()){
                productoEncontrado=producto;
                break;
            }
        }
        if(productoEncontrado==null){
            throw new EntidadNoEncontradaException("No se encontro ningun producto con el ID ingresado");
        }
        System.out.println("\nProducto Encontrado: "+productoEncontrado.getNombre());
        System.out.println("Deje en blanco o presione Enter si no desea cambiar el valor actual");
        System.out.println("---------------------------------------------");
        System.out.print("Nombre Actual ("+productoEncontrado.getNombre()+"): ");
        String nuevoNombre=teclado.nextLine();
        if(!nuevoNombre.trim().isEmpty()){
            productoEncontrado.setNombre(nuevoNombre);
        }
        System.out.print("Precio Actual ($"+productoEncontrado.getPrecio()+"): ");
        String nuevoPrecioString=teclado.nextLine();
        if(!nuevoPrecioString.trim().isEmpty()){
            productoEncontrado.setPrecio(Double.parseDouble(nuevoPrecioString));
        }
        System.out.print("Stock Actual ("+productoEncontrado.getStock()+"): ");
        String nuevoStockString=teclado.nextLine();
        if(!nuevoStockString.trim().isEmpty()){
            productoEncontrado.setStock(Integer.parseInt(nuevoStockString));
        }
        System.out.print("Descripcion actual ("+productoEncontrado.getDescripcion()+"): ");
        String nuevaDescripcion=teclado.nextLine();
        if(!nuevaDescripcion.trim().isEmpty()){
            productoEncontrado.setDescripcion(nuevaDescripcion);
        }
        System.out.println("\nProducto Modificado con exito!");
        volverAlMenu();
        }catch(NumberFormatException e){
            System.out.println("\nError: El Id ingrtesado debe ser un entero valido");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }  
    }
    private void eliminarProducto(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("Eliminar Producto");
        try{
           if(listaProductos==null || listaProductos.isEmpty()){
           throw new EntidadNoEncontradaException("No hay productos registrados para eliminar");
            }
           System.out.println("\n---Productos Activos---");
           for(Producto producto:listaProductos){
               if(!producto.isEliminado()){
                 System.out.println("ID: "+producto.getId()+" -Nombre: "+producto.getNombre());  
               }   
            }
           System.out.println("----------------------------------------------");
           System.out.print("Ingrese el Id del Producto: ");
           Long idBuscado=Long.parseLong(teclado.nextLine());
           Producto productoEncontrado=null;
           for(Producto producto:listaProductos){
              if(producto.getId().equals(idBuscado)&&!producto.isEliminado()){
                productoEncontrado=producto;
                break;
              }
            }
            if(productoEncontrado==null){
                throw new EntidadNoEncontradaException("No se encontro ningun producto activo con el ID ingresado");
            }
            System.out.print("\nEsta seguro que desea eliminar el producto "+productoEncontrado.getNombre()+"? (S/N): ");
            String confirmacion=teclado.nextLine();
            if(confirmacion.trim().equalsIgnoreCase("S")){
                productoEncontrado.setEliminado(true);
                System.out.println("Producto eliminado con exito! ");
            }else{
                System.out.println("\nOperacion cancelada");
            }
            volverAlMenu();
            
        }catch(NumberFormatException e){
            System.out.println("\nError: El ID ingresado debe ser un numero entero valido");
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }

    @Override
    protected void mostrarOpciones() {
        System.out.println("1. Listar Productos");
        System.out.println("2. Crear Producto");
        System.out.println("3.Modificar Productos");
        System.out.println("4.Eliminar Productos");
        System.out.println("0.Volver al Menu Principal");
    }

    @Override
    protected void procesarOpcion(int opcion) {
        switch(opcion){
            case 1:
                listarProductos();
                break;
            case 2:
                crearProducto();
                break;
            case 3:
                modificarProducto();
                break;
            case 4:
                eliminarProducto();
                break;
            case 0:
                System.out.println("Saliendo del Menu de Productos...");
                break;
            default:
                System.out.println("Opcion no válida");
                break;
                
        }
    }
}
