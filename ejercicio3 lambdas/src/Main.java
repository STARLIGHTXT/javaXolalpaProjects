import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        List<Integer>lista= Arrays.asList(1,2,3,4,5);
        System.out.println("Imp´rimir con lambdas:");
        Consumer<Integer>imprimir=n-> System.out.println("Numero:"+n);
        for (Integer lis:lista){
            imprimir.accept(lis);
        }
        System.out.println("Imprimir con cllase anonima:");
        Consumer<Integer> num = new Consumer<Integer>() {
            @Override
            public void accept(Integer n) {
                System.out.println("Numero: "+n);
            }
        };
        for (Integer nume:lista){
            num.accept(nume);
        }
    }
}
