import java.util.ArrayList;

public class GestionAnimales {
    public static boolean agregarAnimal(ArrayList<Animal>lista,Animal a){
        for (Animal anim: lista){
            if (anim.getNombre().equalsIgnoreCase(a.getNombre())){
                System.out.println("Animal duplicado...");
                return false;
            }
        }
        lista.add(a);
        return true;
    }
    public static void mostrarTodos(ArrayList<Animal>lista){
        for (Animal anim: lista){
            if (anim instanceof Perro perro){
                System.out.println("Nombre: "+perro.getNombre()+"Edad: "+perro.getEdad());
                perro.emitirSonido();
            }else if (anim instanceof Gato gato){
                System.out.println("Nombre: "+gato.getNombre()+"Edad: "+gato.getEdad());
                gato.emitirSonido();
            } else if (anim instanceof Vaca vaca) {
                System.out.println("Nombre: "+vaca.getNombre()+"Edad: "+vaca.getEdad());
                vaca.emitirSonido();
            }
        }
    }
    public static void hacerSonidoATodos(ArrayList<Animal>lista){
        for (Animal anim: lista){
            if (anim instanceof Perro perro){
               perro.emitirSonido();
            }else if (anim instanceof Gato gato){
                gato.emitirSonido();
            } else if (anim instanceof Vaca vaca) {
                vaca.emitirSonido();
            }
        }
    }
}
