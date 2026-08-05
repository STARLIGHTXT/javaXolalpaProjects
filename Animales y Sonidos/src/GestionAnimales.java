import java.util.ArrayList;

public class GestionAnimales {
    static void agregarAnimal(ArrayList<Animal>lista, Animal a){
        lista.add(a);
    }
    static void mostrarTodos(ArrayList<Animal>lista){
        if (lista.isEmpty()){
            System.out.println("Aun no hay animales agregados...");
        }else {
            for (Animal anim:lista){
                System.out.println(anim.toString());
            }
        }
    }
    static void hacerSonarTodos(ArrayList<Animal>lista){
        if (lista.isEmpty()){
            System.out.println("Desbes agregar animales primero");//esto esta mal pero con try-catch creo que se puede arreglar
        }else {
            for (Animal anim:lista){
                anim.hacerSonido();
            }
        }
    }
}
