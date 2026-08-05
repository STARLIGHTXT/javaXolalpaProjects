import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        //se crea un nuevo repositorio y se agregan los numeros 10,20,30
        Repositorio<Number> nuevoRepo=new Repositorio<>();
        nuevoRepo.agregar(10);
        nuevoRepo.agregar(20);
        nuevoRepo.agregar(30);
        //se crea la lista de enteros  con los numeros 1,2,3
        List<Integer>listaEnteros=new ArrayList<>();
        listaEnteros.add(1);
        listaEnteros.add(2);
        listaEnteros.add(3);
        //el repositorio contiene los numeros 10,20 y 30 y se copiara al repo la lista de enteros , dando  10,20,30,1,2,3
        nuevoRepo.copiar(listaEnteros);
        System.out.println("Imprimiendo el repositorio:");
        nuevoRepo.mostrar();
        //Se inicializa una lista de tipo Object vacia , el repositorio creado anteriormente pasará su contenido a la lista de tipo Object
        List<Object>listoObject=new ArrayList<>();
        nuevoRepo.moverA(listoObject);
        System.out.println("Imprimiendo la lista tipop Object:");
        for (Object lis:listoObject){
            System.out.println(lis);
        }

    }
}
