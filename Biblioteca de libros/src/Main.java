import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Libros> listaLibros = Arrays.asList(
                new Libros("El Quijote", "Cervantes", 1605, "Novela"),
                new Libros("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo Mágico"),
                new Libros("1984", "George Orwell", 1949, "Distopía"),
                new Libros("Fahrenheit 451", "Ray Bradbury", 1953, "Ciencia Ficción"),
                new Libros("Orgullo y prejuicio", "Jane Austen", 1813, "Romance"),
                new Libros("El principito", "Antoine de Saint-Exupéry", 1943, "Fábula"),
                new Libros("Crimen y castigo", "Fiódor Dostoyevski", 1866, "Novela Psicológica"),
                new Libros("El hobbit", "J.R.R. Tolkien", 1937, "Fantasía"),
                new Libros("Pedro Páramo", "Juan Rulfo", 1955, "Realismo Mágico"),
                new Libros("La sombra del viento", "Carlos Ruiz Zafón", 2001, "Misterio"),
                new Libros("Ficciones", "Jorge Luis Borges", 1944, "Cuento")
        );
        //1.-Ordenar libros por año de publicación (de más antiguo a más reciente).
        System.out.println("=====ORDENAR POR AÑO DE PUBLICACION=====");
        List<Libros> ordenLibros = new ArrayList<>(listaLibros);
        ordenLibros.stream()
                .sorted(Comparator.comparing(Libros::getAnioPublicacion)
                        .reversed()).forEach(System.out::println);//preguntar como se hace esto con lambda
        //2.-Ordenar por género y luego por año.
        System.out.println("=====ORDENAR POR GENERO Y LUEGO POR AÑO=====");
        ordenLibros.stream()
                .sorted(Comparator.comparing(Libros::getGenero)
                        .thenComparing(Libros::getAnioPublicacion))
                .forEach(System.out::println);
        //3.-Filtrar libros publicados después de 1950.
        System.out.println("=====FILTRAR LIBROS PUBLICADOS APARTIR DE 1950=====");
        ordenLibros.stream()
                .filter(libros -> libros.getAnioPublicacion() > 1950)
                .sorted(Comparator.comparing(Libros::getAnioPublicacion))
                .forEach(System.out::println);
        //4.-Filtrar libros de género "Novela" o "Ciencia ficción".
        System.out.println("=====FILTRAR LIBROS POR GENERO NOVELA Y CIENCIA FICCION=====");
        ordenLibros.stream()
                .filter(Libros -> Libros.getGenero().equals("Novela") || Libros.getGenero().equals("Ciencia Ficción"))
                .forEach(System.out::println);
        //5.-Mostrar los libros cuyo título contenga la letra "e".
        System.out.println("=====MOSTRAR LIBROS CON TITULO QUE CONTIENE ALMENOS UNA E =====");
        ordenLibros.stream().filter(Libros -> Libros.getTitulo().toLowerCase().contains("e"))
                .forEach(System.out::println);
    }
}