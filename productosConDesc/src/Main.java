import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(lista());
        //1.-Filtrar productos con stock>0 y precio >50
        System.out.println("=====Filtrar productos con stock>0 y precio >50=====");
        lista.stream().filter(l->l.getPrecioNormal()>50 && l.getStock()>0).forEach(System.out::println);
        //2.-Obtener nombres de los productos con descuento en mayusculas
        System.out.println("=====Obtener nombres de los productos con descuento en mayusculas=====");
        lista.stream().filter(l->Optional.ofNullable(l.getPrecioConDescuento()).isPresent())//filtra los productos que tienen descuento
                .map(l->l.getNombreProd().toUpperCase()).forEach(System.out::println);
        //3.-Ordena productos por precio de menor a mayor:
        System.out.println("=====Ordena productos por precio de menor a mayor=====");
        lista.stream().sorted(Comparator.comparing(Producto::getPrecioNormal)).forEach(System.out::println);
        //4.-Mostrar el producto con el precio mas alto:
        System.out.println("=====Mostrar el producto con el precio mas alto=====");
        lista.stream().max(Comparator.comparing(Producto::getPrecioNormal)).ifPresent(System.out::println);
        //5.-
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el nombre ");
        var nombre=entrada.nextLine();
        Optional<Producto>productoEncontrado=buscarProdPorNombre(lista,nombre);
        if (productoEncontrado.isPresent()){
            Producto p=productoEncontrado.get();
            if (Optional.ofNullable(p.getPrecioConDescuento()).isPresent()){
                System.out.println("Nombre:"+p.getNombreProd()+" Precio  con descurnto:"+p.getPrecioConDescuento());
            }else {
                System.out.println("Nombre:"+p.getNombreProd()+" Precio sin descuento:"+p.getPrecioNormal());
            }
        }else {
            System.out.println("Producto no encontrado");
        }
    }

    private static Optional<Producto> buscarProdPorNombre(List<Producto> lista, String nombre) {
        return lista.stream().filter(l->l.getNombreProd().equalsIgnoreCase(nombre)).findFirst();
    }

    private static List<Producto>lista(){
        List<Producto>listaProd= Arrays.asList(
                new Producto("Laptop", 1200.0, 5, 1080.0),
                new Producto("Mouse", 25.0, 20, null),
                new Producto("Teclado", 45.0, 0, 40.0),
                new Producto("Monitor", 300.0, 8, null),
                new Producto("Auriculares", 80.0, 12, 72.0)
        );
        return listaProd;
    }
}
