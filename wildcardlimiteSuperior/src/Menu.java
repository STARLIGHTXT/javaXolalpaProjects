import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<Integer>listaEnteros=new ArrayList<>();
        List<Double>listaDouble=new ArrayList<>();
        listaEnteros.add(5);
        listaEnteros.add(6);
        listaEnteros.add(7);
        var res1=ClaseUtilitaria.sumarLista(listaEnteros);
        System.out.println("Suna de enteros:"+res1);
        listaDouble.add(5.5);
        listaDouble.add(8.5);
        listaDouble.add(12.5);
        var res2=ClaseUtilitaria.sumarLista(listaDouble);
        System.out.println("Suna de doubles:"+res2);
    }
}
