import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Supplier<Double>aleatorio=()->Math.random();
        System.out.println("Solucion con lambdas:");
        for (int i=0;i<3;i++){
            System.out.printf(" %.2f ",aleatorio.get());
        }
        System.out.println();
        System.out.println("Solucion con clase anonima:");
        Supplier<Double>numAle=new Supplier<Double>() {
            @Override
            public Double get() {
                return Math.random();
            }
        };
        for (int i=0;i<3;i++){
            System.out.printf(" %.2f ",numAle.get());
        }
    }
}
