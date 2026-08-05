import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Productos>listaProductos= Arrays.asList(
                new Productos("Laptop",1200.0,"Computacion",5),
                new Productos("WH-1000XM5", 399.99, "Audio", 12),
                new Productos("Galaxy Watch 6", 299.99, "Wearables", 8),
                new Productos("Kindle Paperwhite", 149.99, "E-Readers", 15),
                new Productos("iPad Air", 599.99, "Tablets", 6),
                new Productos("GoPro HERO12", 399.99, "Fotografia", 10),
                new Productos("G Pro X Superlight", 159.99, "Perifericos", 20),
                new Productos("BlackWidow V4", 169.99, "Perifericos", 14),
                new Productos("SoundLink Flex", 149.99, "Audio", 25),
                new Productos("Chromecast 4K", 49.99, "Streaming", 30),
                new Productos("EOS R50", 679.99, "Fotografia", 4),
                new Productos("ProProjector 4K", 799.99, "Proyectores", 3),
                new Productos("Wifi Mesh Deco X20", 179.99, "Redes", 9),
                new Productos("DualSense Edge", 199.99, "Gaming", 18),
                new Productos("Smart Lock Touch", 199.99, "Hogar Inteligente", 7),
                new Productos("T5 EVO 2TB", 189.99, "Almacenamiento", 11)
        );
        //1.-Ordenar productos por precio de menor a mayor
        System.out.println("=====ORDEN DE PRODUCTOS POR PRECIO MENOR A MAYOR=====");
        List<Productos>ordenamientoLista= new ArrayList<>(listaProductos);
        ordenamientoLista.stream()
                .sorted(Comparator.comparing(Productos::getPrecio))
                .forEach(System.out::println);
        //2.-Ordenar por categoria y luego por precio
        System.out.println("=====ORDENADO POR CATEGORIA , LUEGO POR PRECIO=====");
        ordenamientoLista.stream().sorted(Comparator.comparing(Productos::getCategoria).thenComparing(Productos::getPrecio))
                .forEach(System.out::println);
        //3.-Filtrar productos por precio mayor a 100(yo lo aumento a 300)
        System.out.println("=====PRODUCTOS CON PRECIO MAYOR A 300=====");
        listaProductos.stream().filter(m->m.getPrecio()>300).forEach(System.out::println);
        //4.-Filtrar productos de la categoria Computacion y Audio
        System.out.println("=====FILTRADO DE PRODUCTOS DE TIPO COMPUTACION Y AUDIO=====");
        listaProductos.stream().filter(m->m.getCategoria().equals("Computacion")|| m.getCategoria().equals("Audio")).forEach(System.out::println);
        //5.-Mostrar productos cuyo nombre contenga la letra e
        System.out.println("=====PRODUCTOS QUE CONTENGAN e EN EL NOMBRE=====");
        listaProductos.stream().filter(m->m.getNombre().toLowerCase().contains("e")).forEach(System.out::println);
    }
}
