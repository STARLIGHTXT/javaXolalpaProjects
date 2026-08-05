import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        List<Integer>numeros= Arrays.asList(1,2,3,4,5);
        Consumer<Integer>duplicar=n-> System.out.println(n*2);
        for (Integer n:numeros){
            duplicar.accept(n);
        }
    }
}
