import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Libro>lista=new ArrayList<>(listaLibros());
        System.out.println("=====AGRUPAR LIBROS POR GENERO=====");
        Map<String,List<Libro>>agruparPorGenero=lista.stream().collect(Collectors.groupingBy(Libro::getGenero));
        agruparPorGenero.forEach((genero,listalib)->{
            System.out.println("Genero: "+genero);
            listalib.forEach(System.out::println);
        });
        System.out.println("=====calcular promedio de calificaciones por genero=====");
        Map<String,Double>promPorGenero=lista.stream().collect(Collectors.groupingBy(Libro::getGenero,Collectors.averagingDouble(Libro::getCalificacion)));
        promPorGenero.forEach((genero,prom)->{
            System.out.println("Genero: "+genero+"-Promedio de calificacion: "+prom);
        });
        System.out.println("=====OBTENER EL LIBRO MAS ANTIGUO DE CADA GENERO=====");
        Map<String, Optional<Libro>>libroMasAntiguo=lista.stream().collect(Collectors.groupingBy(Libro::getGenero,Collectors.minBy(Comparator.comparing(Libro::getAnio))));
        libroMasAntiguo.forEach((genero,libro)->{
            System.out.println("Genero: "+genero);
            if (libro.isPresent()){
                Libro l=libro.get();
                System.out.println("Titulo: "+l.getTitulo()+" AÑO: "+l.getAnio());
            }else {
                System.out.println("Libro no encontrado");
            }
            System.out.println("=====CONTAR CUANTOS LIBROS HAY POR GENERO=====");
            Map<String,Long>numeroPorGenero=lista.stream().collect(Collectors.groupingBy(Libro::getGenero,Collectors.counting()));
            numeroPorGenero.forEach((generoA,num)->{
                System.out.println("Genero: "+generoA+" Numero libros: "+num);
            });
        });
        System.out.println("=====CALCULAR EL PROMEDIO DE AÑOS DE PUBLICACION POR GENERO=====");
        Map<String,Double>promAniosPublicacion=lista.stream().collect(Collectors.groupingBy(Libro::getGenero,Collectors.averagingDouble(Libro::getAnio)));
        promAniosPublicacion.forEach((genero,anios)->{
            System.out.println("Genero: "+genero+ "Años: "+anios);
        });
        System.out.println("Genero con el  promedio mas alto :");
        promAniosPublicacion.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(l->System.out.println("Genero: "+l.getKey()+" Promedio mas alto: "+l.getValue()));
    }
    private static List<Libro>listaLibros(){
        List<Libro>lista= Arrays.asList(
                new Libro("El Quijote", "Cervantes", "Novela", 1605, 4.5),
                new Libro("1984", "Orwell", "Ciencia ficción", 1949, 4.7),
                new Libro("El Principito", "Saint-Exupéry", "Infantil", 1943, 4.9),
                new Libro("Fahrenheit 451", "Bradbury", "Ciencia ficción", 1953, 4.2),
                new Libro("Cien años de soledad", "García Márquez", "Novela", 1967, 4.8),
                new Libro("Dune", "Herbert", "Ciencia ficción", 1965, 4.6),
                new Libro("El hobbit", "Tolkien", "Fantasía", 1937, 4.4)
        );
        return lista;
    }
}
