import java.util.ArrayList;

public class GestionContactos {
    static boolean agregarContacto(ArrayList<Contacto>lista,Contacto c){
        for (Contacto cont: lista){
            if (cont.getNombre().equalsIgnoreCase(c.getNombre())){
                return false;
            }
        }
        lista.add(c);
        return true;
    }
    static void mostrarTodos(ArrayList<Contacto>lista){
        if (lista.isEmpty()){
            System.out.println("No hay contactos...");
        }else {
            for (Contacto cont: lista){
                System.out.println(cont.toString());
            }
        }
    }
    static Contacto buscarPorNombre(ArrayList<Contacto>lista,String nombre){
        for (Contacto cont: lista){
            if (cont.getNombre().equalsIgnoreCase(nombre)){
                return cont;
            }
        }
        return null;
    }
    static boolean modificarTelefono(ArrayList<Contacto>lista,String nombre,String nuevoTelefono){
       for (Contacto cont: lista){//podría usar la funcion buscar por nombre tambien  pero lo dejaré así para practicar sintaxis
           if (cont.getNombre().equalsIgnoreCase(nombre)){
               cont.setTelefono(nuevoTelefono);
               return true;
           }
       }
       return false;
    }
    static boolean eliminarContacto(ArrayList<Contacto>lista,String nombre){
        Contacto resContacto=buscarPorNombre(lista,nombre);
        if (resContacto!=null){
            lista.remove(resContacto);
            return true;
        }
        return false;
    }
}
