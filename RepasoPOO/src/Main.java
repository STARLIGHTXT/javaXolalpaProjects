import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto>lista=new ArrayList<>(listaProductos());
        System.out.println("=====FILTRAR PRODUCTOS CON STOCK MAYOR QUE 0=====");
        lista.stream().filter(l->l.getStock()>0).forEach(System.out::println);
        System.out.println("=====MOSTRAR PRECIO FINAL DE CADA PRODUCTO=====");
        lista.stream().forEach(l-> System.out.println("Nombre: "+l.getNombre()+" | Precio final: "+l.calcularPrecioFinal()));
        System.out.println("=====AGRUPAR PRODUCTOS POR TIPO=====");
        Map<String,List<Producto>>agruparPorTipo=lista.parallelStream().collect(Collectors.groupingBy(l->l instanceof ProductoDigital ? "Producto Digital":"Producto Fisico"));
        agruparPorTipo.forEach((tipo,producto)->{
            System.out.println("\nTipo: "+tipo);
            producto.forEach(l-> System.out.println(l.getNombre()));
        });
        System.out.println("=====OBTENER EL PRODUCTO MAS CARO POR PRECIO FINAL====");
        lista.stream().max(Comparator.comparing(Producto::calcularPrecioFinal)).ifPresent(System.out::println);
        System.out.println("=====BUSCAR PRODUCTO POR NOMBRE =====");
        Scanner entrada = new Scanner(System.in);
        try {
            System.out.println("Ingresa el nombre del producto a buscar:");
            var nombreProd=entrada.nextLine();
            Optional<Producto> prodEncontrado= ClaseUtilitaria.buscarPorNombre(lista, nombreProd);
            if (prodEncontrado.isPresent()){
                Producto p=prodEncontrado.get();
                System.out.println(p);
            }else {
                System.out.println("Producto no encontrado");
            }
        }catch (IllegalArgumentException e){
            System.out.println("Error al ingresar nombre..."+e.getMessage());
        }
    }
    private static List<Producto>listaProductos(){
        List<Producto>lista= Arrays.asList(
                new ProductoFisico("Laptop Pro", 1200.0, 10, 2.5),
                new ProductoFisico("Teclado Mecánico", 85.0, 25, 0.9),
                new ProductoFisico("Monitor 4K", 350.0, 8, 5.2),
                new ProductoFisico("Mochila", 45.0, 15, 0.8),
                new ProductoFisico("Silla Ergonómica", 220.0, 5, 14.0),

                // Productos Digitales
                new ProductoDigital("Curso de Java Stream API", 29.99, 999, "https://download.com/java-streams"),
                new ProductoDigital("Ebook Java Avanzado", 15.0, 999, "https://download.com/ebook-java"),
                new ProductoDigital("Licencia IDE IntelliJ Ultimate", 149.0, 50, "https://download.com/license-key"),
                new ProductoDigital("Plantilla Web Premium", 19.5, 999, "https://download.com/web-template"),
                new ProductoDigital("Paquete de Iconos 3D", 9.99, 999, "https://download.com/icons-3d")
        );
        return lista;
    }
}
