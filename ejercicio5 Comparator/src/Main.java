import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String>lista= Arrays.asList("Luis","Carlos","Ana","Martha");
        System.out.println("Solucion con clase anonima:");
        lista.sort(
                new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });
        System.out.println(lista);
//        for (String listaNomb:lista){
//            System.out.println(listaNomb);
//        }
        System.out.println("Solucion con lambdas:");
        List<String>nuevoNombres=Arrays.asList("Daniel","Martha","Josue","Damian","Camila");
        Comparator<String>comp=(s1,s2)->s1.compareTo(s2);
        nuevoNombres.sort(comp);
        System.out.println(nuevoNombres);
    }
}
