import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<String>nombres= Arrays.asList("Ana","Luis","Carlos","Martha","Pedro");
        Function<String,Integer>cadena=n->n.length();
        Consumer<String>imprimir=(s)-> System.out.println("Nombre:"+s+" Largo:"+s.length());
        System.out.println("Resolucion con lambdas:");
        for (String nomb:nombres){
            //System.out.println(cadena.apply(nomb));
            imprimir.accept(nomb);

        }
        System.out.println("Resolucion con clases anonimas:");
        Function<String,Integer>nuevaCadena=new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
        Consumer<String>nuevaImpresion=new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println("Nombre:"+s+" Longitud:"+s.length());
            }
        };
        for (String nomb:nombres){
            nuevaImpresion.accept(nomb);
        }
    }
}
