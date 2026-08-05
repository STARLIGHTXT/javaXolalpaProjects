import java.util.ArrayList;

public class GestionContactos {
    public static boolean agregarContacto(ArrayList<Contacto>lista,Contacto c){
        for (Contacto contact:lista){
            if (contact.getNombre().equalsIgnoreCase(c.getNombre())){
                throw new IllegalArgumentException("Elemento ingresado duplicado, no se puede agregar...");
            }
        }
        lista.add(c);
        return true;
    }
    public static void mostrarTodos(ArrayList<Contacto>lista){
        if (lista.isEmpty()){
            throw new IllegalArgumentException("La lista está vacía");// no se si el tipo de excepcion se acorrecto  tal vez con el illegalargument sea el correcto
        }else {
            for (Contacto contact:lista){
                System.out.println("Nombre: "+contact.getNombre()+" | Numero: "+contact.getTelefono()+" | E-Mail: "+contact.getEmail());
            }
        }
    }
    public static Contacto buscarPorNombre(ArrayList<Contacto>lista,String nombre){
        for (Contacto contact:lista){
            if (contact.getNombre().equalsIgnoreCase(nombre)){
                return contact;
            }
        }
        return null;
    }
}
