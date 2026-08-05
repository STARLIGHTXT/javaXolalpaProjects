import java.util.List;

public class ClaseUtilitaria {
    public static void agregarNumeros(List<? super Integer>lista){
        lista.add(10);
        lista.add(20);
        lista.add(30);
        for (Object num:lista){
            System.out.println(num);
        }
    }
}
