import java.util.List;
import java.util.Objects;

public class ClaseUtilitaria {
    public static void imprimirLista(List<?> lista){
        for (Object l:lista){
            if (l instanceof Persona p){
                p.tipo();
            }
        }
    }
}
