import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Venta>lista=new ArrayList<>(listaVentas());
        System.out.println("=====AGRUPAR VENTAS POR VENDEDOR=====");
        Map<String,List<Venta>>ventasPorVendedor=lista.stream().collect(Collectors.groupingBy(Venta::getVendedor));
        ventasPorVendedor.forEach((vendedor,ventas)->{
            System.out.println("Vendedor: "+vendedor);
            ventas.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR TOTAL DE INGRESOS POR VENDEDOR=====");
        Map<String,Double>totalIngresos=lista.stream().collect(Collectors.groupingBy(Venta::getVendedor,Collectors.summingDouble(l->l.getPrecioUnitario()*l.getCantidad())));
        totalIngresos.forEach((vendedor,precio)->{
            System.out.println("Vendedor: "+vendedor+" total ingresos: "+precio);
        });
        System.out.println("=====PRODUCTO MAS VENDIDO  por cantidad total=====");
        Map<String,Integer>prodMaVendido=lista.stream().collect(Collectors.groupingBy(Venta::getProducto,Collectors.summingInt(Venta::getCantidad)));
        prodMaVendido.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(l-> System.out.println("Nombre Producto: "+l.getKey()+" Cantidad: "+l.getValue()));
        System.out.println("====CALCULO DE PROMEDIO DE PRECIO UNITARIO POR VENDEDOR=====");
        Map<String,Double>precioUporVendedor=lista.stream().collect(Collectors.groupingBy(Venta::getVendedor,Collectors.averagingDouble(Venta::getPrecioUnitario)));
        precioUporVendedor.forEach((vendedor,precio)->{
            System.out.println("Vendedor: "+vendedor+ " Precio unitario promedio: "+precio);
        });
        System.out.println("Vendedor con mayores ingresos:");
        precioUporVendedor.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
    }
    private static List<Venta>listaVentas(){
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
