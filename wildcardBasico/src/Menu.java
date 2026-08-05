import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        //Llista de stringd
        List<String>listaString=new ArrayList<>();
        listaString.add("Juan");
        listaString.add("Carlos");
        listaString.add("Daniela");
        ClaseUtilitaria.imprimirLista(listaString);

        List<Integer> listaEnteros=new ArrayList<>();
        listaEnteros.add(12);
        listaEnteros.add(13);
        listaEnteros.add(14);
        listaEnteros.add(15);
        ClaseUtilitaria.imprimirLista(listaEnteros);

        List<Persona>listaPersonas=new ArrayList<>();
        Ingeniero nuevoInge=new Ingeniero("Carlos","Telematica");
        listaPersonas.add(nuevoInge);
        Doctor nuevoDoc=new Doctor("Juan","3458437");
        listaPersonas.add(nuevoDoc);

        ClaseUtilitaria.imprimirLista(listaPersonas);
    }
}
