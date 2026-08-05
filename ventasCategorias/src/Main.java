import java.util.*;
public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(listaProductos());
        System.out.println("=====FILTRAR PRODUCTOS CON STOCK>0 Y PRECIO >50 QUE TENGAN DESCUENTO=====");
        lista.stream().filter(p->p.getStock()>0)
                .filter(p->p.getPrecioNormal()>50 && Optional.ofNullable(p.getPrecioConDescuento()).isPresent())
                .forEach(System.out::println);
        System.out.println("=====OBTENER LISTA DE NOMBRES DE PRODUCTOS  DE LA CATEGORIA ELECTRONICA CON DESCUENTO  EN MAYUSCULAS===== ");
       lista.stream().filter(p->p.getCategoria().equalsIgnoreCase("Electrónica") && Optional.ofNullable(p.getPrecioConDescuento()).isPresent())
               .map(p->p.getNombreProducto().toUpperCase())
               .forEach(System.out::println);
        System.out.println("======ORDENAR PRODUCTOS POR CATEGORIA Y LUEGO POR PRECIO CON DESCUENTO(SI NO TIENE DESCUENTO USAR PRECIO ORIGINAL=====)");
        lista.stream().sorted(Comparator.comparing(Producto::getCategoria).thenComparing(p->p.getPrecioConDescuento()!=null ? p.getPrecioConDescuento():p.getPrecioNormal()))
                .forEach(System.out::println);
        System.out.println("=====CALCULAR PRECIO TOTAL  DE TODOS LOS PRODUCTOS(PRECIO ORIGINAL) DE LA CATEGORIA OFICINA=====");
        double precio=lista.stream().filter(p->p.getCategoria().equalsIgnoreCase("Oficina")).mapToDouble(Producto::getPrecioNormal).sum();
        System.out.println("Precio total:"+precio);
        System.out.println("=====BUSCAR PRODUCTO POR NOMBRE=====");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingresa el nombre del producto:");
        var nombre = entrada.nextLine();
        Producto prodPorNombre=buscarProductoPorNombre(lista,nombre).orElseThrow(()->new NoSuchElementException("Elemento no encontrado"));
        System.out.println("Categoria: "+prodPorNombre.getCategoria()+" Precio:"+prodPorNombre.precioConDescuentoGen());
    }

    private static Optional<Producto> buscarProductoPorNombre(List<Producto> lista, String nombre) {
        return lista.stream().filter(p->p.getNombreProducto().equalsIgnoreCase(nombre)).findFirst();
    }

    private static List<Producto>listaProductos(){
        List<Producto>lista= Arrays.asList(
                new Producto("Laptop", "Electrónica", 1200.0, 5, 1080.0),
                new Producto("Mouse", "Electrónica", 25.0, 20, null),
                new Producto("Teclado", "Electrónica", 45.0, 0, 40.0),
                new Producto("Silla", "Oficina", 150.0, 8, null),
                new Producto("Escritorio", "Oficina", 300.0, 4, 270.0),
                new Producto("Lámpara", "Hogar", 40.0, 12, null),
                new Producto("Cafetera", "Hogar", 80.0, 6, 72.0)
        );
        return lista;
    }
}
