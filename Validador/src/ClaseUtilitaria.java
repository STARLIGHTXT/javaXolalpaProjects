import java.util.ArrayList;
import java.util.List;

public class ClaseUtilitaria {

    public static List<?> filtrarValidos(List<?>lista, ValidadorEmail validador){
        List<Object> nuevaLista=new ArrayList<>();
        for (Object lis:lista){
            if (validador.validar(lis)){
                nuevaLista.add(lis);
            }
        }
        return nuevaLista;
    }
}
