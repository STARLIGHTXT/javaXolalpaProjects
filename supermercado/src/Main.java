import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(listaProductos());
        System.out.println("=====FILTRAR PRODUCTOS DE CATEGORIA FRUTAS Y MOSTRARLOS=====");
        lista.stream().parallel().filter(p->p.getCategoria().equalsIgnoreCase("Frutas")).forEach(System.out::println);//convertir un stream en parallelstream
        System.out.println("=====CALCULAR EL PRECIO DE TODOS LOS PRODUCTOS DE LA CATEGORIA LACTEOS=====");
        var totalLacteos=lista.parallelStream().filter(l->l.getCategoria().equalsIgnoreCase("Lácteos")).mapToDouble(p->p.getPrecio()*p.getCantidad()).sum();
        System.out.println("Total de productos lacteos: "+totalLacteos);
        System.out.println("=====OBTENER EL PRODUCTO CON EL PRECIO MAS BAJO=====");
        lista.parallelStream().min(Comparator.comparing(Producto::getPrecio)).ifPresent(p-> System.out.println(p));
        System.out.println("=====AGRUPAR LOS PRODUCTOS  POR CATEGORIA=====");
        Map<String,List<Producto>> productosPorCategoria= lista.parallelStream().collect(Collectors.groupingBy(Producto::getCategoria));
        productosPorCategoria.forEach((categoria,productos)->{
            System.out.println("Categoria: "+categoria);
            productos.forEach(p-> System.out.println("-"+p));
        });
        System.out.println("=====CALCULAR EL PRECIO PROMEDIO DE LOS PRODUCTOS DE CADA CATEGORIA Y MOSTRAR LA CATEGORÍA CON EL PRECIO PROMEDIO MAS ALTO=====");
        Map<String,Double>precioProm=lista.parallelStream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.averagingDouble(Producto::getPrecio)));
        //imprimir
        precioProm.forEach((categoria,precio)->{
            System.out.println("Promedio: "+categoria+" $ "+precio);
        });
        //mostrar precio promedio mas alto
        precioProm.entrySet().parallelStream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(maxEntry->System.out.println("La categoria con el promedio mas alto es : "+maxEntry.getKey()+" con $"+maxEntry.getValue()));
    }
    private static List<Producto> listaProductos(){
        List<Producto>lista= Arrays.asList(
                new Producto("Manzana", "Frutas", 50, 1.2),
                new Producto("Leche", "Lácteos", 30, 1.5),
                new Producto("Pan", "Panadería", 20, 0.8),
                new Producto("Plátano", "Frutas", 40, 0.9),
                new Producto("Queso", "Lácteos", 15, 3.0),
                new Producto("Croissant", "Panadería", 25, 1.1),
                new Producto("Fresa", "Frutas", 60, 2.5),
                new Producto("Yogur", "Lácteos", 45, 1.0)
        );
        return lista;
    }
}
