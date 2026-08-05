import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<String>listaNombres= Arrays.asList("Ana","Luis","Carlos","Martha","Pedro");
        System.out.println("Resuelto con lambdas");
        Function<String,Integer>conversion=n->n.length();
        Consumer<String>imprimir=n-> System.out.println("Nombre:"+n+" lenght:"+conversion.apply(n));
        for (String s:listaNombres){
            //System.out.println(conversion.apply(s));
            imprimir.accept(s);
        }
        System.out.println("Resuelto con clases anonimas:");
        Function<String,Integer>nuevaTransformacion=new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
        Consumer<String>nuevaImpresion=new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println("Nombre:"+s+" lenght:"+s.length());
            }
        };
        for (String dato:listaNombres){
            //System.out.println(nuevaTransformacion.apply(dato));
            nuevaImpresion.accept(dato);
        }
    }
}
