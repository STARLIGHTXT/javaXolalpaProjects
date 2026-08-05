import java.util.ArrayList;
import java.util.Scanner;

public class PruebaTareas {
    public static void main(String[] args) {
        ArrayList<Tarea>lista=new ArrayList<>();
        Scanner entrada =new Scanner(System.in);
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar tarea (pedir descripción)
                    
                    2.-Mostrar todas las tareas
                    
                    3.-Mostrar solo tareas pendientes
                    
                    4.-Marcar tarea como completada (pedir índice)
                    
                    5.-Eliminar tarea (pedir índice)
                    
                    6.-Salir""");
            System.out.println("Ingresa la opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR TAREA=====");
                    System.out.println("Ingresa una tarea:");
                    var tareaDescripcion=entrada.nextLine();
                    Tarea nuevaTarea=new Tarea(tareaDescripcion);
                    GestionTareas.agregarTarea(lista,nuevaTarea);
                }
                case 2->{
                    System.out.println("=====MOSTRAR TODAS LAS TAREAS=====");
                    GestionTareas.mostrarTodas(lista);
                }
                case 3->{
                    System.out.println("=====MOSTRAR SOLO TAREAS PENDIENTES=====");
                    GestionTareas.mostrarPendientes(lista);
                }
                case 4->{
                    System.out.println("=====MARCAR TAREA COMO COMPLETADA======");
                    System.out.println("Ingresa el indice de la tarea:");
                    var indice=Integer.parseInt(entrada.nextLine());
                    boolean compeltado=GestionTareas.marcarCompletada(lista,indice);
                    if (compeltado){
                        System.out.println("Tarea marcada como completada");
                    }else {
                        System.out.println("La tarea aun no se ha completado...");
                    }
                }
                case 5->{
                    System.out.println("=====ELIMINAR TAREA=====");
                    System.out.println("Ingresa el indice de la tarea a eliminar:");
                    var indice=Integer.parseInt(entrada.nextLine());
                    boolean eliminarPorIndice=GestionTareas.eliminarTarea(lista,indice);
                    if (eliminarPorIndice){
                        System.out.println("Tarea eliminada");
                    }else {
                        System.out.println("No se pudo eliminar la tarea...");
                    }
                }
                case 6->{
                    System.out.println("Salir...");
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango...");
                }
            }
        }while (estado!=6);
    }
}
