import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Venta>lista=new ArrayList<>(listaVentas());
        System.out.println("=====AGRUPAR VENTAS POR VENDEDOR=====");
        Map<String,List<Venta>>ventasPorVendedor=lista.stream().collect(Collectors.groupingBy(Venta::getVendedor));
        ventasPorVendedor.forEach((vendedor,ventasLista)->{
            System.out.println("Vendedor: "+vendedor);
            ventasLista.forEach(l-> System.out.println(ventasLista));
        });
        System.out.println("====CALCULAR TOTAL DE INGRESOS POR VENDEDOR=====");
        Map<String,Double>totalVentasPorVendedor=lista.stream().collect(Collectors.groupingBy(Venta::getVendedor,Collectors.summingDouble(l->l.getPrecio()*l.getStock())));
        totalVentasPorVendedor.forEach((vendedor,total)->{
            System.out.println("Vendedor: "+vendedor+" Total ingresos: "+total);
        });
        System.out.println("=====OBTENER EL PRODUCT MAS VENDIDO POR CANTIDAD TOTAL=====");
        Map<String,Integer>productoMasVendido=lista.stream().collect(Collectors.groupingBy(Venta::getNombreArticulo,Collectors.summingInt(Venta::getStock)));
        productoMasVendido.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
        System.out.println("====CALCULAR PROMEDIO DE PRECIO UNITARIO POR VENDEDOR=====");
        Map<String,Double>promPrecioUnitario=lista.parallelStream().collect(Collectors.groupingBy(Venta::getVendedor,Collectors.averagingDouble(Venta::getPrecio)));
        promPrecioUnitario.forEach((vendedor,precioUnit)->{
            System.out.println("Vendedor: "+vendedor+" Precio unitario promedio: $"+precioUnit);
        });
        System.out.println("=====MOSTRAR VENDEDOR CON MAYOR INGRESO=====");
        totalVentasPorVendedor.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(l-> System.out.println("Vendedor: "+l.getValue()+" Ingresos: "+l.getKey()));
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
