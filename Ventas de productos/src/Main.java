import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Venta>lista=new ArrayList<>(listaVentas());
        System.out.println("=====FILTRAR VENTAS CON CON CANTIDAD >2 Y PRECIO UNITARIO >50=====");
        lista.parallelStream().filter(l->l.getCantidad()>2 && l.getPrecioUnitario()>50).forEach(System.out::println);
        System.out.println("=====CALCULAR TOTOAL DE VENTAS DE TODOS LOS PRODUCTOS VENDIDOS POR ANA=====");
        double tootalAna=lista.parallelStream().filter(l->l.getVendedor().equalsIgnoreCase("Ana")).mapToDouble(l->l.getPrecioUnitario()*l.getCantidad()).sum();
        System.out.println("Total vendido por Ana: $"+tootalAna);
        System.out.println("=====OBTENER LA VENTA CON EL MAYOR TOTAL(USANDO OPTIONAL )=====");
        lista.parallelStream().max(Comparator.comparing(l->l.getCantidad()*l.getPrecioUnitario())).ifPresent(l->{
            System.out.println("Vendedor:"+l.getVendedor()+" venta maxima: $"+(l.getCantidad()*l.getPrecioUnitario()));
        });
        System.out.println("=====AGRUPAR VENTAS POR VENDEDOR=====");
        Map<String,List<Venta>>listaventas=lista.parallelStream().collect(Collectors.groupingBy(Venta::getVendedor));
        listaventas.forEach((vendedor,venta)->{
            System.out.println("Vendedor:"+vendedor);
            venta.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR TOTAL DE INGRESOS POR VENDEDOR=====");
        Map<String,Double>totalPorVendedor=lista.parallelStream().collect(Collectors.groupingBy(Venta::getVendedor,Collectors.summingDouble(v->v.getPrecioUnitario()* v.getCantidad())));
        totalPorVendedor.forEach((vendedor,total)-> System.out.println("Vendedor:"+vendedor+" Total ingresos: $"+total));
        System.out.println("=====PRODUCTO MÁS VENDIDO (MAYOR CANTIDAD TOTAL VENDIDA)=====");
        Map<String,Integer>cantidadPorProducto=lista.parallelStream().collect(Collectors.groupingBy(Venta::getProducto,Collectors.summingInt(Venta::getCantidad)));
        cantidadPorProducto.entrySet().parallelStream().max(Map.Entry.comparingByValue()).ifPresent(e->{
            System.out.println("Producto: "+e.getKey()+" unidades vendidas: "+e.getValue());
        });
        System.out.println("=====RANKING DE PRODUCTOS POR INGRESOS (ORDEN DESCENDENTE)=====");
        Map<String,Double>ingresosPorProducto=lista.parallelStream().collect(Collectors.groupingBy(Venta::getProducto,Collectors.summingDouble(v->v.getCantidad()* v.getPrecioUnitario())));
        ingresosPorProducto.entrySet().stream().sorted(Map.Entry.<String,Double>comparingByValue().reversed()).forEach(e->{
            System.out.println("Producto: "+e.getKey()+" ingresos: $"+e.getValue());
        });
    }
    private static List<Venta> listaVentas(){
        List<Venta>lista= Arrays.asList(
                new Venta("Laptop", "Ana", 2, 1200.0),
                new Venta("Mouse", "Luis", 5, 25.0),
                new Venta("Teclado", "Carlos", 3, 45.0),
                new Venta("Monitor", "Ana", 1, 300.0),
                new Venta("Auriculares", "Luis", 4, 80.0),
                new Venta("Parlante", "Carlos", 2, 150.0),
                new Venta("Laptop", "Luis", 1, 1200.0),
                new Venta("Impresora", "Ana", 1, 250.0),
                new Venta("Proyector", "Carlos", 1, 500.0)
        );
        return lista;
    }
}
