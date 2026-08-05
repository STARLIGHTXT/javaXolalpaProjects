import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Libro>listaLib=new ArrayList<>(listaLibros());
        System.out.println("=====FILTRAR LIBROS PUBLICADOS DESPUES DE 1900 Y CALIFICACION >=4.5=====");
        listaLib.stream().filter(l->l.getAnio()>1900)
                .filter(l->l.getCalificacion()>4.5)
                .forEach(System.out::println);
        System.out.println("=====OBTENER TITULOS DE LIBROS CON RESEÑA=====");
        listaLib.stream().filter(l->Optional.of(l.getCalificacion()).isPresent()).map(Libro::getTitulo).forEach(System.out::println);
        System.out.println("=====ORDENAR LIBROS POR CALIFICACION DE MAYOR A MENOR====");
        listaLib.stream().sorted(Comparator.comparing(Libro::getCalificacion).reversed()).forEach(System.out::println);
        System.out.println("=====CALCULAR EL PROMEDIO DE CALIFICACION ES  DE TODOS LOS LIBROS=====");
        listaLib.stream().mapToDouble(Libro::getCalificacion).average().ifPresent(System.out::println);
        System.out.println("====BUSCAR LIBRO POR AUTOR====");
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el autor:");
        var autor=entrada.nextLine();
        Optional<Libro>libroBuscado=buscarLibroPorAutor(listaLib,autor);
        libroBuscado.ifPresent(l -> System.out.println("Titulo:" + l.getTitulo() + " Calificacion: " + l.getCalificacion()));
    }

    private static Optional<Libro> buscarLibroPorAutor(List<Libro> listaLib, String autor) {
        return Optional.of(listaLib.stream().filter(l -> l.getAutor().equalsIgnoreCase(autor)).findFirst().orElseThrow(() -> new NoSuchElementException("No existe el autor: " + autor)));
    }

    private static List<Libro> listaLibros(){
        List<Libro>lista= Arrays.asList(
                new Libro("El Quijote", "Cervantes", 1605, 4.5, "Clásico"),
                new Libro("1984", "Orwell", 1949, 4.7, null),
                new Libro("El Principito", "Saint-Exupéry", 1943, 4.9, "Fábula"),
                new Libro("Fahrenheit 451", "Bradbury", 1953, 4.2, null),
                new Libro("Cien años de soledad", "García Márquez", 1967, 4.8, "Obra maestra")
        );
        return lista;
    }
}
