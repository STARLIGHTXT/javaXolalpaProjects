import java.util.ArrayList;

public class GestionProductos {
    public static boolean agregarProductos(ArrayList<Producto>lista,Producto p){
        for (Producto prod: lista){
            if (prod.getNombre().equalsIgnoreCase(p.getNombre())){
                System.out.println("Producto duplicado, no se agregó");
                return false;
            }
        }
        lista.add(p);
        return true;
    }
    public static void mostrarTodos(ArrayList<Producto>lista){
        for (Producto prod:lista){
            System.out.println("Producto: "+prod.getNombre());
        }
    }
    public static void aplicarDescuentoPorNombre(ArrayList<Producto>lista,String nombre,int porcentaje){
        double precioFinal=0.0;
       for (Producto prod:lista){
           if (prod.getNombre().equalsIgnoreCase(nombre)){
               precioFinal=prod.aplicarDescuento(porcentaje);
               System.out.println("El porcentaje a´plicado fue: "+porcentaje);
               System.out.println("El precio final es: "+precioFinal);
               prod.setPrecio(precioFinal);
               return;
           }
       }
        System.out.println("Producto no encontrado...");
    }
}
