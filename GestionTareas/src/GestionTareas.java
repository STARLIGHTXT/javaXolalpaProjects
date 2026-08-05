import java.lang.reflect.Array;
import java.util.ArrayList;

public class GestionTareas {
    public static void agregarTarea(ArrayList<Tarea>lista,Tarea t){
        lista.add(t);//sin validacion de duplicados
    }
    public static void mostrarTodas(ArrayList<Tarea>lista){
        if (lista.isEmpty()){
            System.out.println("No hay tareas aun...");
        }else {
            for (Tarea tareas: lista){
                tareas.mostrarInfo();
            }
        }
    }
    public static void mostrarPendientes(ArrayList<Tarea>lista){
        for (Tarea tareas:lista){
            if (!tareas.isCompletada()){
                tareas.mostrarInfo();
            }
        }
    }
    public static boolean marcarCompletada(ArrayList<Tarea>lista,int indice){
        int indiceJava=indice-1;
        if (indiceJava>0 && indiceJava< lista.size()){
            lista.get(indice).marcarCompletada();
            return true;
        }
        return false;
    }
    public static boolean eliminarTarea(ArrayList<Tarea>lista,int indice){
        int indiceJava=indice-1;
        if (indiceJava>=0 && indiceJava< lista.size()){
            lista.remove(indiceJava);
            return true;
        }
        return false;
    }
}
