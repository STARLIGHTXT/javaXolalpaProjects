import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Integer>lista= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Consumer<Integer>multiplicador=n-> System.out.println(n*2);
        System.out.println("Resolviendo con lambda");
        Predicate<Integer>numero=n->n%2==0;
        for (Integer m:lista){
            if (numero.test(m)){
                multiplicador.accept(m);
            }
        }
        System.out.println("Resolviendo con clase anonima");
        List<Integer>o=Arrays.asList(10,9,8,7,6,5,4,3,2,1);
        Predicate<Integer>nuevaLista=new Predicate<Integer>() {
            @Override
            public boolean test(Integer n) {
                return n%2==0;
            }
        };
        for (Integer num:o){
            if (nuevaLista.test(num)){
                multiplicador.accept(num);
            }
        }
    }
}
