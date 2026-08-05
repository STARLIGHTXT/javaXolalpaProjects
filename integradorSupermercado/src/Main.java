import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(listaProductos());
        System.out.println("=====FILTRAR PRODUCTOS DE LA CATEGORIA FRUTAS=====");
        lista.stream().filter(l->l.getCategoria().equalsIgnoreCase("Frutas")).forEach(System.out::println);
        System.out.println("=====CALCULAR EL PRECIO TOTAL  DE TODOS LOS PRODUCTOS DE LA CATEGORÍA LACTEOS=====");
        double total=lista.stream().filter(l->l.getCategoria().equalsIgnoreCase("Lácteos")).mapToDouble(l->l.getStock()*l.getPrecio()).sum();
        System.out.println("$"+total);
        System.out.println("=====OBTENER EL PRODUCTO CON EL PRECIO MAS BAJO=====");
        lista.stream().min(Comparator.comparing(Producto::getPrecio)).ifPresent(l-> System.out.println("Nombre: "+l.getNombre()+" Precio:"+l.getPrecio()));
        System.out.println("=====AGRUPAR LOS PRODUCTOS POR CATEGORÍA=====");
        Map<String,List<Producto>>agruparPorCategoria=lista.parallelStream().collect(Collectors.groupingBy(Producto::getCategoria));
        //imprimir
        agruparPorCategoria.forEach((cat,prod)->{
            System.out.println("Categoria: "+cat);
            prod.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR EL PRECIO PROMEDIO DE LOS PRODUCTOS DE CADA CATEGORIA Y MOSTRAR LA CATEGORIA CON EL PRECIO PROMEDIO MAS ALTO=====");
        Map<String,Double>promedioPorCat=lista.parallelStream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.averagingDouble(Producto::getPrecio)));
        promedioPorCat.forEach((categoria,prom)->{
            System.out.println("Categoria: "+categoria+" Promedio de precio: "+prom);
        });
        System.out.println("=====PRECIO PROMEDIO MAS ALTO=====");
        promedioPorCat.entrySet().parallelStream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
    }
    private static List<Producto>listaProductos(){
        List<Producto>lista= Arrays.asList(
                new Producto("Manzana Fuji", "Frutas", 120, 1.5),
                new Producto("Plátano Tabasco", "Frutas", 200, 0.8),
                new Producto("Fresa Orgánica", "Frutas", 50, 3.2),
                new Producto("Leche Entera", "Lácteos", 60, 1.8),
                new Producto("Queso Gouda", "Lácteos", 25, 4.5),
                new Producto("Yogur Griego", "Lácteos", 40, 2.2),
                new Producto("Mantequilla", "Lácteos", 30, 2.0),
                new Producto("Laptop Pro", "Electrónica", 15, 1200.0),
                new Producto("Mouse Inalámbrico", "Electrónica", 50, 25.5),
                new Producto("Monitor 4K", "Electrónica", 8, 350.0),
                new Producto("Silla Ergonómica", "Muebles", 12, 180.0),
                new Producto("Cuaderno A5", "Papelería", 100, 4.5),
                new Producto("Mochila para Laptop", "Accesorios", 25, 45.0),
                new Producto("Cafetera Espresso", "Hogar", 10, 110.0),
                new Producto("Termo de Acero", "Hogar", 35, 22.0)
        );
        return lista;
    }
}
