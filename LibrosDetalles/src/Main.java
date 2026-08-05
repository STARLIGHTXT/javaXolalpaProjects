import java.util.*;

public class Main {
    /**
     *
     */
    public static void main(String[] args) {
        List<Libro>listaLibros=new ArrayList<>(listaLibros());
        //1.-Filtrar libros publicados después de 1900 y con calificación mayor a 4.5.
        System.out.println("=====FILTRAR LIBROS DESPUES DE 1900 Y CALIF> 4.5=====");
        listaLibros.stream().filter(n->n.getAnio()>1900 && n.getCalificacion()>4.5).forEach(System.out::println);
        //2.-Obtener una lista con los títulos de los libros en mayúsculas.
        System.out.println("=====LISTA CON TITULOS EN MAYUSCULA=====");
        listaLibros.stream()
                .map(n->n.getTitulo().toUpperCase())
                .forEach(System.out::println);
        //3.-Ordenar libros por año de publicación de más antiguo a más reciente.
        System.out.println("=====ORDENAR POR AÑO DE PUBLICACION=====");
        listaLibros.stream()
                .sorted(Comparator.comparing(Libro::getAnio))
                .forEach(System.out::println);
        //4.-Mostrar el libro con la calificación más alta (usando max con Comparator).
        System.out.println("=====LIBRO CON MAYOR CALIFICACION=====");
        listaLibros.stream().max(Comparator.comparing(Libro::getCalificacion)).ifPresent(System.out::println);
        //5.-Buscar un libro por título con Optional; si existe, mostrar su año y calificación.
        System.out.println("=====BUSCAR LIBRO POR TITULO=====");
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el titulo:");
        var titulo=entrada.nextLine();
        Optional<Libro>buscarLibro=busquedaPorTitulo(listaLibros,titulo);
        if (buscarLibro.isPresent()){
            Libro libroEncontrado=buscarLibro.get();
            System.out.println("Libro encontrado: "+"Año:"+libroEncontrado.getAnio()+" Calificacion:"+libroEncontrado.getCalificacion());
        }else {
            System.out.println("Libro no encontredo");
        }
    }

    private static Optional<Libro> busquedaPorTitulo(List<Libro> listaLibros, String titulo) {
        return listaLibros.stream().filter(l->l.getTitulo().equalsIgnoreCase(titulo)).findFirst();
    }

    private static List<Libro>listaLibros(){
        List<Libro>lista= Arrays.asList(
                new Libro("El Quijote", 1605, 4.5),
                new Libro("1984", 1949, 4.7),
                new Libro("El Principito", 1943, 4.9),
                new Libro("Fahrenheit 451", 1953, 4.2),
                new Libro("Cien años de soledad", 1967, 4.8)
        );
        return  lista;
    }
}
