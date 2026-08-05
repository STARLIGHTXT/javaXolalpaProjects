import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<Producto>productos=new ArrayList<>();
        FiltroPrecio filtro=new FiltroPrecio(500);
        productos.add(new Producto("Lata de atun",250,450));
        productos.add(new Producto("Comida para perro",810,530));
        productos.add(new Producto("Kilo de cebolla",40,1450));
        productos.add(new Producto("Pastillas para la gripa",1030,1000));
        productos.add(new Producto("libreta",40,50));
        for (Producto prod:productos){
            boolean resultadoFiltro = filtro.filtrar(prod);
            if (resultadoFiltro){
                System.out.println(prod.getNombre()+" Cumple con el precio maximo");
            }
        }
    }
}
