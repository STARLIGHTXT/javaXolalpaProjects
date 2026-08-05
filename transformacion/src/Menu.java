import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Menu {
    public static void main(String[] args) {
        List<String>nombres= Arrays.asList("Ana","Luis","Carlos","Martha","Pedro");
        Function<String,Integer>largo=s->s.length();
        for (String nomb:nombres){
            System.out.println(nomb+":"+largo.apply(nomb));
        }
    }
}
