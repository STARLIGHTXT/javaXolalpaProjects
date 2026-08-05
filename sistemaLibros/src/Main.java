import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Catalogo>catalogoOrdenado=new ArrayList<>(catalogoLibros());
        System.out.println("====LIBROS DISPONIBLES=====");
        for (Catalogo l:catalogoOrdenado){
            System.out.println("ID."+l.getIdLibro()+" - Autor:"+l.getAutor()+" - Libro:"+l.getTituloLibro());
        }
        System.out.println("=====BUSCAR POR ID=====");
        System.out.println("Ingresa el id :");
        int id=Integer.parseInt(entrada.nextLine());
        Optional<Catalogo>encontrarLibro= buscarLibroPorId(catalogoOrdenado,id);
        if (encontrarLibro.isPresent()){
            Catalogo c=encontrarLibro.get();
            System.out.println("Libro encontrado... "+"Titulo:"+c.getTituloLibro()+" Autor:"+c.getAutor()+" Año:"+c.getAnioLibro());
            if (obtenerResenia(c).isPresent()){
                System.out.println("Reseña:"+c.getResenia());
            }else {
                System.out.println("Sin reseña");
            }
        }else {
            System.out.println("Libro no encontrado");
        }
        System.out.println("=====MOSTRAR TODOS LOS LIBROS DEL GENERO Distopía=====");
        catalogoOrdenado.stream().filter(n->n.getGenero().contains("Distopía")).forEach(System.out::println);
        System.out.println("=====ORDENAR LIBROS POR AÑO DE PUBLICACION=====");
        catalogoOrdenado.stream().sorted(Comparator.comparing(Catalogo::getAnioLibro)).forEach(System.out::println);
        System.out.println("=====MOSTRAR TITULOS DE LIBROS CON RESEÑA=====");
        catalogoOrdenado.stream().filter(n->n.getResenia()  !=null).map(Catalogo::getTituloLibro).forEach(System.out::println);
    }//metodos
    //1.-Buscar por id
    private static Optional<Catalogo> buscarLibroPorId(List<Catalogo>catalogoLib,int id) {
        return catalogoLib.stream().filter(n->n.getIdLibro()==id).findFirst();
    }
    //2.-Obtener reseña
    private static Optional<Double>obtenerResenia(Catalogo c){
        return Optional.ofNullable(c.getResenia());
    }
    //simulacion de la base de datos
    private static List<Catalogo> catalogoLibros(){
        List<Catalogo>listaLibros= Arrays.asList(
                new Catalogo("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo Mágico", 4.8),
                new Catalogo("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Novela", null), // Sin reseña
                new Catalogo("1984", "George Orwell", 1949, "Distopía", 4.7),
                new Catalogo("El principito", "Antoine de Saint-Exupéry", 1943, "Fábula", 4.9),
                new Catalogo("Fahrenheit 451", "Ray Bradbury", 1953, "Ciencia Ficción", null), // Sin reseña
                new Catalogo("Crónica de una muerte anunciada", "Gabriel García Márquez", 1981, "Novela", 4.5),
                new Catalogo("Un mundo feliz", "Aldous Huxley", 1932, "Distopía", null), // Sin reseña
                new Catalogo("El hobbit", "J.R.R. Tolkien", 1937, "Fantasía", 4.8),
                new Catalogo("Pedro Páramo", "Juan Rulfo", 1955, "Realismo Mágico", null), // Sin reseña
                new Catalogo("Rayuela", "Julio Cortázar", 1963, "Novela", 4.3)
        );
        return listaLibros;
    }
}
