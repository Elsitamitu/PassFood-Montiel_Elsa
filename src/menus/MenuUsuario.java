   
package menus;
import Entidades.Usuario;
import Enums.Rol;
import java.util.List;
import PasFoodException.*;
/**
 *
 * @author Heidi
 */
public class MenuUsuario extends MenuBase{
    private List<Usuario>listaUsuarios;

    public MenuUsuario(List<Usuario> listaUsuarios) {
        super("Gestion de Usuarios");
        this.listaUsuarios = listaUsuarios;
    }
    @Override
    protected void mostrarOpciones(){
        System.out.println("1.Listar Usuarios");
        System.out.println("2.Crear Usuario");
        System.out.println("3.Modificar Usuario");
        System.out.println("4.Eliminar Usuario");
        System.out.println("0.Volver al Menu Principal");
    }
    @Override
    protected void procesarOpcion(int opcion){
        switch(opcion){
            case 1:
                listarUsuarios();
                break;
            case 2:
                crearUsuario();
                break;
            case 3:
                modificarUsuario();
                break;
            case 4:
                eliminarUsuario();
                break;
            case 0:
                System.out.println("Volviendo al Menu Principal...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
    private void listarUsuarios(){
        System.out.println("\n-----------------------------------------------");
        System.out.println("--------------Lista de Usuarios------------------");
        try{
        if(listaUsuarios==null || listaUsuarios.isEmpty()){
           throw new EntidadNoEncontradaException("No hay usuarios registrados en el sistema");
        }
        for(Usuario usuario:listaUsuarios){
            System.out.println(usuario);
        }
        System.out.println("-------------------------------------------------");
        volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }
    
    private void crearUsuario(){
        System.out.println("\n----------Registrar nuevo usuario--------------");
        try{
            
        System.out.print("Ingrese el email(identificador unico): ");
        String mail=teclado.nextLine().trim();
        if(mail.isEmpty() || !mail.contains("@")){
            throw new DatoNumericoInvalidoException("El mail ingresado no es valido o esta vacio");
        }
        for(Usuario usuario:listaUsuarios){
            if(usuario.getMail().equalsIgnoreCase(mail)){
                throw new RegistroDuplicadoException("Error: ya existe un usuario registrado con ese mail");
            }
        }
        System.out.print("Ingrese el Nombre: ");
        String nombre=teclado.nextLine().trim();
        if(nombre.isEmpty()){
            throw new CampoObligatorioVacioException("El nombre no puede estar vacio");
        }
        System.out.print("Ingrese el Apellido: ");
        String apellido=teclado.nextLine().trim();
        if(apellido.isEmpty()){
            throw new CampoObligatorioVacioException("El apellido no puede estar vacio");
        }
        System.out.print("Ingrese el celular: ");
        String celular=teclado.nextLine().trim();
        System.out.print("Ingrese la contraseña: ");
        String contraseña=teclado.nextLine().trim();
        if(contraseña.isEmpty()){
            throw new CampoObligatorioVacioException("La contraseña no puede estar vacia");
        }
        System.out.println("\nSeleccione el Rol del Usuario");
        System.out.println("1.ADMINISTRADOR");
        System.out.println("2.CLIENTE");
        System.out.print("Opcion: ");
        String opcionRol=teclado.nextLine().trim();
        if(opcionRol.isEmpty()){
            throw new CampoObligatorioVacioException("El Rol no puede estar vacio");
        }
        Rol rolSeleccionado=null;
        if(opcionRol.equals("1")){
           rolSeleccionado=Rol.ADMIN; 
        }else if(opcionRol.equals("2")){
            rolSeleccionado=Rol.CLIENTE;
        }else{
            throw new DatoNumericoInvalidoException("Opcion rol incorrecta, debe elegir 1 o 2");
        }
        Usuario nuevoUsuario=new Usuario(nombre,apellido,mail,celular,contraseña,rolSeleccionado);
        long idUsuario=listaUsuarios.size()+1;
        nuevoUsuario.setId(idUsuario);
        listaUsuarios.add(nuevoUsuario);
        System.out.println("\nUsuario registrado con exito!!Se le asigno el Id: "+idUsuario);
        volverAlMenu();
        }catch(CampoObligatorioVacioException e){
            System.out.print("\nError: "+e.getMessage());
            volverAlMenu();
        }catch(RegistroDuplicadoException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }catch(DatoNumericoInvalidoException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }
    private void modificarUsuario(){
        System.out.println("\n---Usuarios Disponibles---");
        try{
        if(listaUsuarios==null || listaUsuarios.isEmpty()){
            System.out.println("No hay usuarios registrados en el sistema");
            volverAlMenu();
            return;
        }
        System.out.println("\n---Lista de Usuarios en el Sistema---");
        for(Usuario usuario:listaUsuarios){
            System.out.println(usuario);
        }
        System.out.println("\n----------------------------------------------");
        System.out.print("Ingrese el email del usuario que desea modificar: ");
        String mailBuscado=teclado.nextLine().trim();
        if(mailBuscado.isEmpty()){
            throw new CampoObligatorioVacioException("Debe ingresar un mail para poder buscar");
        }
        Usuario usuarioEncontrado=null;
        for(Usuario usuario:listaUsuarios){
            if(usuario.getMail().equalsIgnoreCase(mailBuscado)){
                usuarioEncontrado=usuario;
                break;
            }
        }
        if(usuarioEncontrado==null){
            throw new EntidadNoEncontradaException("el mail: "+mailBuscado+" no corresponde a ningun usuario registrado");
        }
            System.out.println("\nUsuario encontrado: "+usuarioEncontrado.getNombre()+" "+usuarioEncontrado.getApellido());
            System.out.println("Deje vacio y presione ENTER si no desa cambiar el campo");
            System.out.print("Nuevo Nombre: ");
            String nuevoNombre=teclado.nextLine();
            if(!nuevoNombre.trim().isEmpty()){
                usuarioEncontrado.setNombre(nuevoNombre);
            }
            System.out.print("Nuevo Apellido: ");
            String nuevoApellido=teclado.nextLine();
            if(!nuevoApellido.trim().isEmpty()){
                usuarioEncontrado.setApellido(nuevoApellido);
            }
            System.out.print("Nuevo celular: ");
            String nuevoCelular=teclado.nextLine();
            if(!nuevoCelular.trim().isEmpty()){
                usuarioEncontrado.setCelular(nuevoCelular);
            }
            System.out.print("Nueva contraseña: ");
            String nuevaContraseña=teclado.nextLine();
            if(!nuevaContraseña.trim().isEmpty()){
                usuarioEncontrado.setContraseña(nuevaContraseña);
            }
            System.out.println("\nDatos Actualizados con exito!!");
            volverAlMenu();
        }catch(CampoObligatorioVacioException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }catch(EntidadNoEncontradaException e){
            System.out.println("\nError: "+e.getMessage());
            volverAlMenu();
        }
    }
    private void eliminarUsuario(){
        System.out.println("\n-------------Eliminando Usuario----------------");
        try{
        if(listaUsuarios==null || listaUsuarios.isEmpty()){
            System.out.println("No hay usuarios registrados en el sistema");
            volverAlMenu();
            return;
        }
        System.out.println("\n-----------------------------------------------");
        listarUsuarios();
        System.out.print("Ingrese el email del usuario que desea eliminar: ");
        String mailBuscado=teclado.nextLine().trim();
        if(mailBuscado.isEmpty()){
            throw new CampoObligatorioVacioException("Debe ingresar un mail para poder eliminar");
        }
        Usuario usuarioAEliminar=null;
        for(Usuario usuario:listaUsuarios){
            if(usuario.getMail().equalsIgnoreCase(mailBuscado)){
                usuarioAEliminar=usuario;
                break;
            }
        }
        if(usuarioAEliminar==null){
            throw new EntidadNoEncontradaException("No se encontro ningun usuario con email: "+mailBuscado);
        }
        listaUsuarios.remove(usuarioAEliminar);
        System.out.println("El usuario con email "+mailBuscado+" ha sido eliminado");
        volverAlMenu();
    }catch(CampoObligatorioVacioException e){
        System.out.println("\nError :"+e.getMessage());
        volverAlMenu();
    }catch(EntidadNoEncontradaException e){
        System.out.println("\nError :"+e.getMessage());
        volverAlMenu();
    }   
}
}

