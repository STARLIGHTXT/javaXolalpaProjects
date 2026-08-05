import java.util.ArrayList;

public class GestionBiblioteca {
    static boolean agregarLibro(ArrayList<Libro> lista,Libro nuevo){
       for (Libro lib:lista){
           if (lib.getLibro().equalsIgnoreCase(nuevo.getLibro())){
               System.out.println("El libro ya existe");
               return false;
           }
       }
        System.out.println("Libro agregado correctamente ");
        lista.add(nuevo);
        return true;
    }

    static void mostrarTodos(ArrayList<Libro> lista) {//podria mejorarlo haciendo que se muestre un mensaje si no hay libros
        for (Libro lib : lista) {
            System.out.println(lib.toString());
        }
    }
    static void mostrarDisponibles(ArrayList<Libro> lista){
        for (Libro lib: lista){
            if (!lib.isPrestado()){
                System.out.println(lib.toString());
            }
        }
    }
    static Libro buscarPorTitulo(ArrayList<Libro> lista,String titulo){
        for (int i=0;i< lista.size();i++){
            if (lista.get(i).getLibro().equalsIgnoreCase(titulo)){
                return lista.get(i);
            }
        }
        return null;
    }
    static boolean prestarLibro(ArrayList<Libro>lista,String titulo){
        for (int i=0;i< lista.size();i++){
            if (lista.get(i).getLibro().equalsIgnoreCase(titulo)&& !lista.get(i).isPrestado()){
                lista.get(i).prestar();
                return true;
            }
        }
        System.out.println("No se ha podido prestar el libro...");
        return false;
    }
    static boolean devolverLibro(ArrayList<Libro> lista,String titulo){
        for (int i=0;i< lista.size();i++){
            if (lista.get(i).getLibro().equalsIgnoreCase(titulo) && lista.get(i).isPrestado()){
                lista.get(i).devolver();
                return true;
            }
        }
        System.out.println("Libro no encontrado");
        return false;
    }
}
