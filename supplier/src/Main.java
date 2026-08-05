import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Supplier<Double>aleatorio=()->Math.random();
        for (int i=0;i<3;i++){
            System.out.println(aleatorio.get());
        }
    }
}