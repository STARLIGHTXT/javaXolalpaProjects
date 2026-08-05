import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista= new ArrayList<>(listaProductos());
        System.out.println("=====AGRUPAR POR CATEGORIA=====");
        Map<String,List<Producto>>agrupar=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria));
        agrupar.forEach((cat,prod)->{
            System.out.println("Categoria: "+cat);
            prod.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR PRECIO TOTAL SIN DESCUENTO POR CATEGORIA=====");
        Map<String,Double>totalSinDescuento=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.summingDouble(Producto::getCosto)));
        totalSinDescuento.forEach((cat,cost)->{
            System.out.println("Categoria: "+cat+" Total: $"+cost);
        });
        System.out.println("=====PRECIO TOTAL CON DESCUENTO POR CATEGORIA=====");
        Map<String, Double>descuento=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.summingDouble(p->Optional.ofNullable(p.getDescuento()).orElse(p.getCosto()))));
        descuento.forEach((cat,desc)->{
            System.out.println("Categoria: "+cat+" Precio con Descuento: "+desc);
        });
        System.out.println("=====PRODUCTO  CON EL MAYOR DESCUENTO EN PORCENTAJE POR CATEGORIA=====");

    }
    private static List<Producto>listaProductos(){
        List<Producto>lista= Arrays.asList(
                new Producto("Laptop", "Electrónica", 1200.0, 1080.0),
                new Producto("Mouse", "Electrónica", 25.0, null),
                new Producto("Teclado", "Electrónica", 45.0, 40.0),
                new Producto("Silla", "Oficina", 150.0, null),
                new Producto("Escritorio", "Oficina", 300.0, 270.0),
                new Producto("Lámpara", "Hogar", 40.0, null),
                new Producto("Cafetera", "Hogar", 80.0, 72.0)
        );
        return  lista;
    }
}
