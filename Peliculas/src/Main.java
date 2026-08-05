import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Pelicula>lista=new ArrayList<>(listaPeliculas());
        System.out.println("=====AGRUPAR PELICULAS POR DIRECTOR=====");
        Map<String,List<Pelicula>>pelisPorDirector=lista.parallelStream().collect(Collectors.groupingBy(Pelicula::getDirector));
        pelisPorDirector.forEach((p,i)->{
            System.out.println("Director: "+p);
            i.forEach(System.out::println);
        });
        System.out.println("=====CALCULAR PROMEDIO DE CALIFICACIONES POR DIRECTOR=====");
        Map<String,Double>promCalifPorDirector=lista.stream().collect(Collectors.groupingBy(Pelicula::getDirector,Collectors.averagingDouble(Pelicula::getCalificacion)));
        promCalifPorDirector.forEach((director,promedio)->{
            System.out.println("Director: "+director+" Promedio de calificaciones: "+promedio);
        });
        System.out.println("=====PELICULA CON MAYOR CALIFICACION POR DIRECTOR=====");
        Map<String, Optional<Pelicula>> peliculaMayorCalif=lista.stream()
                .collect(Collectors.groupingBy(Pelicula::getDirector,Collectors.maxBy(Comparator.comparing(Pelicula::getCalificacion))));

        peliculaMayorCalif.forEach((dir,cal)->{
            if (cal.isPresent()){
                Pelicula p=cal.get();
                System.out.println("Director: "+dir+" Pelicula: "+p.getTitulo()+" Calificacion: "+p.getCalificacion());
            }else {
                System.out.println("Pelicula no encontrada");
            }
        });
        System.out.println("=====CONTEO DE PELICULAS POR DIRECTOR=====");
        Map<String,Long>conteoPelis=lista.stream().collect(Collectors.groupingBy(Pelicula::getDirector,Collectors.counting()));
        conteoPelis.forEach((director,numero)->{
            System.out.println("Director: "+director+" Numero de peliculas: "+numero);
        });
        System.out.println("=====DIRECTOR CON EL PROMEDIO DE CALIFICACIONES MAS ALTO=====");
        Map<String,Double>promAlto=lista.stream().collect(Collectors.groupingBy(Pelicula::getDirector,Collectors.averagingDouble(Pelicula::getCalificacion)));
        promAlto.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
    }
    private static List<Pelicula>listaPeliculas(){
        List<Pelicula>lista= Arrays.asList(
                new Pelicula("Inception", "Ciencia ficción", 2010, "Nolan", 8.8),
                new Pelicula("The Matrix", "Ciencia ficción", 1999, "Wachowski", 8.7),
                new Pelicula("Titanic", "Romance", 1997, "Cameron", 7.8),
                new Pelicula("Avatar", "Ciencia ficción", 2009, "Cameron", 7.8),
                new Pelicula("Gladiador", "Acción", 2000, "Scott", 8.5),
                new Pelicula("El Padrino", "Drama", 1972, "Coppola", 9.2),
                new Pelicula("Pulp Fiction", "Drama", 1994, "Tarantino", 8.9)
        );
        return lista;
    }
}
