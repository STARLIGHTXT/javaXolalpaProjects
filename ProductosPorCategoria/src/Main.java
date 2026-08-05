import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(listaProductos());
        System.out.println("=====AGRUPAR PRODUCTOS POR CATEGORIA=====");
        Map<String,List<Producto>>agrupCat=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria));
        agrupCat.forEach((cat,prods)->{
            System.out.println("Categoria: "+cat);
            prods.forEach(System.out::println);
        });
        System.out.println("=====CANTIDAD DE PRODUCTOS POR CATEGORÍA=====");
        Map<String,Integer>cantidadPorCategoria=lista.stream().collect(Collectors.groupingBy(l->l.getCategoria(),Collectors.summingInt(Producto::getStock)));
        cantidadPorCategoria.forEach(((cat,conteo)->{
            System.out.println("Categoria: "+cat+" Cantidad: "+conteo);
        }));
        System.out.println("=====PRECIO TOTAL POR CATEGORIA=====");
        Map<String,Double>precioPorCat=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.summingDouble(l->l.getPrecio()*l.getStock())));
        precioPorCat.forEach((categoria,precio)->{
            System.out.println("Categoria: "+categoria+" Precio total: "+precio);
        });
        System.out.println("=====PRODUCTO MAS CARO POR CATEGORIA=====");
        Map<String,Optional<Producto>>prodMasCaro=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.maxBy(Comparator.comparing(Producto::getPrecio))));
        prodMasCaro.forEach((categoria,prod)->{
            if (prod.isPresent()){
                Producto p=prod.get();
                System.out.println("Categoria: "+categoria+" Nombre producto: "+p.getNombre()+" Costo: "+p.getPrecio());
            }else {
                System.out.println("Producto no encontrado");
            }
        });
        System.out.println("=====PRECIO ´PROMEDIO POR CATEGORIA=====");
        Map<String,Double>promPorCat=lista.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.averagingDouble(Producto::getPrecio)));
        promPorCat.forEach((cat,precioProm)->{
            System.out.println("Categoria: "+cat+" Precio promedio: "+precioProm);
        });
    }
    private static List<Producto>listaProductos(){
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
