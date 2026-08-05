import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Integer>listaEnteros= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Predicate<Integer>filtro=(n)->n%2==0;
        for (Integer lista:listaEnteros){
            System.out.print((filtro.test(lista)? ","+lista:""));
        }
    }
}
