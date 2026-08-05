import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<String>nombres= Arrays.asList("Ana","Luis","Carlos","Martha","Pedro");
        System.out.println("Solucion con lambda");
        Function<String,Integer>transformar=s->s.length();
        for (String nomb:nombres){
            System.out.println(transformar.apply(nomb));
        }

        System.out.println("Solucion con clase anonima:");
        Function<String,Integer>nuevaTrans=new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
        for (String nom:nombres){
            System.out.println(nuevaTrans.apply(nom));
        }
    }
}
