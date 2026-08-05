import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Integer>enteros= Arrays.asList(5,12,7,15,3,20);

        System.out.println("Resuelto con lambdas:");
        Predicate<Integer>mayorQueTen=(numero)->numero>10;
        for (Integer ent:enteros){
            if (mayorQueTen.test(ent)){
                System.out.println(ent);
            }
        }
        System.out.println("Resuelto con clase anonima:");
        //el objetivo de una clase anonima es ejecutar el metodo dentro de ella , el cual
        //suele ser el metodo de una interfaz funcional
        Predicate<Integer>filtroEnteros=new Predicate<Integer>() {
            @Override
            public boolean test(Integer n) {
                return n>10;
            }
        };
        for (Integer ent:enteros){
            if (filtroEnteros.test(ent)){
                System.out.println(ent);
            }
        }
    }
}
