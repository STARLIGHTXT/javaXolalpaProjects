import java.util.ArrayList;

public class Gestion {
    public static boolean agregarMaterial(ArrayList<Material>lista,Material m){
        for (Material mat:lista){
            if (mat.getTitulo().equalsIgnoreCase(m.getTitulo())){
                throw new IllegalArgumentException("El material ingresado está duplicado , no se puede agregar...");
            }
        }
        lista.add(m);
        return true;
    }
    public static void mostrarTodos(ArrayList<Material>lista){
        for (Material mat: lista){
            System.out.println("Titulo: "+mat.getTitulo()+" | Año: "+mat.getAnio()+" | Tipo: "+mat.getTipo()+" | Estatus: "+mat.isPrestado());
        }
    }
    public static Material buscarMaterialPorTitulo(ArrayList<Material>lista,String titulo){
        for (Material mat:lista){
            if (mat.getTitulo().equalsIgnoreCase(titulo)){
                return mat;
            }
        }
        return null;
    }
    public static boolean prestarMaterial(ArrayList<Material>lista,String titulo){
        Material busquedaPorTitulo=buscarMaterialPorTitulo(lista,titulo);
        if (busquedaPorTitulo!=null && !busquedaPorTitulo.isPrestado()){
            busquedaPorTitulo.prestar();
            return true;
        }
        return false;
    }
    public static boolean devolverMaterial(ArrayList<Material>lista,String titulo){
        Material busquedaPorTitulo=buscarMaterialPorTitulo(lista, titulo);
        if (busquedaPorTitulo!=null && busquedaPorTitulo.isPrestado()){
            busquedaPorTitulo.devolver();
            return true;
        }
        return false;
    }
}
