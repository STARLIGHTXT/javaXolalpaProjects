import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Pelicula>lista=new ArrayList<>(listaPeliculas());
        System.out.println("=====FILTRAR PELICULAS DE CIENCIA FICCION CON CALIFICACION>8=====");
        lista.stream().filter(l->l.getGenero().equalsIgnoreCase("Ciencia ficción"))
                .filter(l->l.getCalificacion()>8).forEach(System.out::println);
        System.out.println("=====CALCULAR PROMEDIO DE CALIFICACIONES  DE PELICULAS DIRIGIDAS POR CAMERON=====");
        lista.stream().filter(l->l.getDirector().equalsIgnoreCase("Cameron")).mapToDouble(Pelicula::getCalificacion).average().ifPresent(l-> System.out.println("Promedio de calificacion de Cameron: "+l));
        System.out.println("=====OBTENER LA PELICULA MAS ANTIGUA=====");
        lista.stream().min(Comparator.comparing(Pelicula::getAnio)).ifPresent(l-> System.out.println("Nombre: "+l.getTitulo()+" Año: "+l.getAnio()));
        System.out.println("=====AGRUPAR PELICULAS POR DIRECTOR Y MOSTRAR RESULTADO======");
        Map<String,List<Pelicula>>agruparPorDirector=lista.parallelStream().collect(Collectors.groupingBy(Pelicula::getDirector));
        agruparPorDirector.forEach((director,listarec)->{
            System.out.println("Director: "+director);
            listarec.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR PROMEDIO DE CALIFICACIONES PO DIRECTOR Y MOSTRAR EL MAS ALTO=====");
        Map<String,Double>promedioCalifPorDirector=lista.parallelStream().collect(Collectors.groupingBy(Pelicula::getDirector,Collectors.averagingDouble(Pelicula::getCalificacion)));
        promedioCalifPorDirector.forEach((director,calif)->{
            System.out.println("Director: "+director+" Calificacion promedio: "+calif);
        });
        System.out.println("=====DIRECTOR CON PRIMEDIO MAS ALTO=====");
        promedioCalifPorDirector.entrySet().parallelStream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
    }
    private static List<Pelicula>listaPeliculas(){
        List<Pelicula>lista= Arrays.asList(
                new Pelicula("Inception", "Ciencia ficción", 2010, "Nolan", 8.8, "Oscar"),
                new Pelicula("The Matrix", "Ciencia ficción", 1999, "Wachowski", 8.7, null),
                new Pelicula("Titanic", "Romance", 1997, "Cameron", 7.8, "Oscar"),
                new Pelicula("Avatar", "Ciencia ficción", 2009, "Cameron", 7.8, null),
                new Pelicula("Gladiador", "Acción", 2000, "Scott", 8.5, "Oscar"),
                new Pelicula("El Padrino", "Drama", 1972, "Coppola", 9.2, "Oscar"),
                new Pelicula("Pulp Fiction", "Drama", 1994, "Tarantino", 8.9, null),
                new Pelicula("Interestelar", "Ciencia ficción", 2014, "Nolan", 8.6, null),
                new Pelicula("El Gran Hotel Budapest", "Comedia", 2014, "Anderson", 8.1, "Globo de Oro")
        );
        return lista;
    }
}
