import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String>lista= Arrays.asList("Luis","Pedro","Juan");
        lista.sort(new Comparator<String>(){

            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });
        System.out.println("Lista ordenada por clase anonima:");
        System.out.println(lista);
        System.out.println("lista ordenada por Lambda");
        Comparator<String> comp=(s1,s2)->s1.compareTo(s2);
        lista.sort(comp.reversed());
        System.out.println(lista);
    }
}
