import java.util.List;
import java.util.Optional;

public class ClaseUtilitaria {
    public static Optional<Producto> buscarPorNombre(List<Producto>lista, String nombre){
        return lista.stream().filter(l->l.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }
}

