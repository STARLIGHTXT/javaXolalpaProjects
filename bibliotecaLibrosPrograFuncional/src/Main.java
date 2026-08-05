import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Libro>lista=new ArrayList<>(listaLibros());
        System.out.println("=====FILTRAR LIBROS DE CIENCIA FICCION CON CALIFICACION >=4.5=====");
        lista.parallelStream().filter(l->l.getGenero().equalsIgnoreCase("Ciencia ficción") && l.getCalificacion()>=4.5).forEach(System.out::println);
        System.out.println("=====CALCULAR EL PROMEDIO DE CALIFICACION DE LOS LIBROS DE NOVELA======");
        lista.parallelStream().filter(l->l.getGenero().equalsIgnoreCase("Novela")).mapToDouble(Libro::getCalificacion).average().ifPresent(l->{
            System.out.println("Promedio: "+l);
        });
        System.out.println("=====OBTENER EL LIBRO MAS ANTIGUO=====");
        Optional<Libro>libroMasAntiguo=lista.parallelStream().min(Comparator.comparing(Libro::getAnio));
        if (libroMasAntiguo.isPresent()){
            Libro l=libroMasAntiguo.get();
            System.out.println(l);
        }else {
            System.out.println("Libro no encontrado");
        }
        System.out.println("=====AGRUPAR LIBROS POR GENERO=====");
        Map<String,List<Libro>>agruparPorGenero=lista.parallelStream().collect(Collectors.groupingBy(Libro::getGenero));
        agruparPorGenero.forEach((categoria,libros)->{
            System.out.println("Categoria: "+categoria);
            libros.forEach(l-> System.out.println(l));
        });
        System.out.println("=====CALCULAR EL PROMEDIO DE AÑOS DE PUBLICACION  POR GENERO Y MOSTRAR EL GENERO CON EL PROMEDIO MAS ALTO=====");
        Map<String,Double>promAnios=lista.parallelStream().collect(Collectors.groupingBy(Libro::getGenero,Collectors.averagingDouble(Libro::getAnio)));
        promAnios.forEach((categoria,prmedio)->{
            System.out.println("Categoria: "+categoria);
            System.out.println("Promedio: "+prmedio);
        });
        promAnios.entrySet().parallelStream()//convirtiendo la variable a una coleccion tipo Set y la vuelve parallelstream
                .max(Map.Entry.comparingByValue())//
                .ifPresent(l-> System.out.println("Genero: "+l.getKey()+" Promedio: "+l.getValue()));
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
