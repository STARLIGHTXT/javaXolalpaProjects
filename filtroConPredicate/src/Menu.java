import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Menu {
    public static void main(String[] args) {
        List<Integer>listaNumero= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Predicate<Integer> esPar=n-> n%2==0;
        for (Integer list:listaNumero){
            System.out.println(esPar.test(list));
        }
    }

}
