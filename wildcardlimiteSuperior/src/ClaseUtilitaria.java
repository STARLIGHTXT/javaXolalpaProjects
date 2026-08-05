import java.util.List;

public class ClaseUtilitaria {
    public static double sumarLista(List<? extends Number>lista){
        double suma=0;
        if (lista == null){
            throw new IllegalArgumentException("Error al ingresar lista");
        }else {
            for (Number l:lista){
                suma +=l.doubleValue();
            }
        }
        return suma;
    }
}
