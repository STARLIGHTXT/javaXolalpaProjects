import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        System.out.println("Solucion con lambdas:");
        Supplier<Double>numeroAle=()->Math.random();
        Predicate<Double>filtro=n->n>0.5;
        for (int i=0;i<5;i++){
            double numeroExtraido=numeroAle.get();
           if (filtro.test(numeroExtraido)){
               System.out.println(numeroExtraido);
           }
        }
        System.out.println("Solucion con clases anonimas:");
        Supplier<Double>nuemrosAleatorios=new Supplier<Double>() {//clase anonima para la interfaz Supplier
            @Override
            public Double get() {
                return Math.random();
            }
        };
        Predicate<Double>filtrarNum=new Predicate<Double>() {
            @Override
            public boolean test(Double num) {
                return num>0.5;
            }
        };
        for (int i=0;i<5;i++){
            double numerRandom=nuemrosAleatorios.get();
            if (filtrarNum.test(numerRandom)){
                System.out.println(numerRandom);
            }
        }
    }
}
