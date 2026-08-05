import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<Number> listaEnteros=new ArrayList<>();
        List<Object> ListaNumeros=new ArrayList<>();
        System.out.println("Lista Number:");
        ClaseUtilitaria.agregarNumeros(listaEnteros);

        System.out.println("Lista Object:");
        ClaseUtilitaria.agregarNumeros(ListaNumeros);
    }
}
