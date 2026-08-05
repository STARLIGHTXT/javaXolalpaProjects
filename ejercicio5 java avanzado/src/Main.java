import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Producto>listaprod=new ArrayList<>(listaProductos());
        System.out.println("=====LISTA DE PRODUCTOS EN MAYUSCULAS=====");
        listaprod.stream().map(n->n.getNombre().toUpperCase()).forEach(System.out::println);// A map se le introduce un predicate
        //1.-
        System.out.println("=====Productos con costo mayor a 100 y stock mayor a 5=====");
        listaprod.stream().filter(n->n.getCosto()>100 && n.getStock()>5 && n.getStock()!=null).forEach(System.out::println);// A filter se le introduce una function
        System.out.println("=====Ordenar productos de menor a mayor=====");
        listaprod.stream().sorted(Comparator.comparing(Producto::getCosto)).forEach(System.out::println);
        System.out.println("=====Producto mas caro=====");
        listaprod.stream().max(Comparator.comparing(Producto::getCosto)).ifPresent(System.out::println);
        System.out.println("=====BUSCA PRODUCCTO POR NOMBRE=====");
        System.out.println("Ingresa el nombre del producto:");
        String nombre=entrada.nextLine();
        Optional<Producto>nombreEncontrado=buscarPorNombre(listaprod,nombre);
        if (nombreEncontrado.isPresent()){
            Producto p=nombreEncontrado.get();
            System.out.println("Precio: "+p.getCosto());
            if (p.getStock()!=null){
                System.out.println("Stock: "+p.getStock());
            }else {
                System.out.println("Stock no introducida");
            }
        }else {
            System.out.println("Producto no encontrado");
        }
    }

    private static Optional<Producto> buscarPorNombre(List<Producto>lista,String nombre) {
        return lista.stream().filter(n->n.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }

    //1.-Filtrar productos con precio mayor a 100 y stock mayor a 5
    //2.-Obtener lista con nombres de todos los productos en mayusculas
    //3.-Ordenar productos por precio de menor a mayor e imprimir
    //4.-Mostrar el producto mas caro
    //simulacion de entrada de datos o base de datos
    private static List<Producto> listaProductos(){
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", 1200.0, 5),
                new Producto("Mouse", 25.0, 20),
                new Producto("Teclado", 45.0, null),
                new Producto("Monitor", 300.0, 8),
                new Producto("Auriculares", 80.0, 12),
                new Producto("Parlante", 150.0, 6)
        );
        return productos;
    }
}
