import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        //Collectors.toList
        List<String> nombres=List.of("Carlos","Armando","Juan","Pablo","Daniela");
        List<String>nombresConA=nombres.stream()
                .filter(n->n.contains("a"))
                .collect(Collectors.toList());
        System.out.println(nombresConA);
    }
}
