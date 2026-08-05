import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<String> listaNombres=new ArrayList<>();
        listaNombres.add("Braulio");
        listaNombres.add("Xolalpa");
        listaNombres.add("Carlos");
        listaNombres.add("Daniela");
        listaNombres.add("Juan");
        //clase anonima
//        Comparador nuevoComp=new Comparador() {
//            @Override
//            public void comparaCadenas() {
//                Collections.sort(listaNombres);
//                System.out.println("Lista ordenada:");
//                for (String lista:listaNombres){
//                    System.out.println(lista);
//                }
//            }
//        };
        //nuevoComp.comparaCadenas();
        System.out.println("Resolucion con lambdas");
        //RESOLVIENDO CON LAMBDAS
        Comparador comparar=()->{
                Collections.sort(listaNombres);
                System.out.println("Lista ordenada:");
                for (String lista:listaNombres){
                    System.out.println(lista);
                }
        };
        comparar.comparaCadenas();
    }
}
