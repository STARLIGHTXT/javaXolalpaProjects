import java.util.Scanner;

public class BibliotecaPrueba {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        String busqueda;
        Biblioteca biblioteca= new Biblioteca();
        Libro libros1=new Libro("EL Quijote","Miguel");
        Libro libros2=new Libro("El pato Y la Zorra","Zarabia");
        Libro libros3=new Libro("Algebra Lineal","Valdor");
        biblioteca.agregarLibro(libros1);
        biblioteca.agregarLibro(libros2);
        biblioteca.agregarLibro(libros3);
        biblioteca.mostrarTodos();
        var cont=0;
        do {
            System.out.println("Ingresa el titulo del libro que deseas buscar:");
            busqueda=entrada.nextLine();
            var resultadoBusqueda=biblioteca.buscarPorTitulo(busqueda);
            if (resultadoBusqueda==null){
                System.out.println("Libro no encontrado...");
                cont++;
            }else {
                resultadoBusqueda.mostrarInfo();
                cont++;
            }
        }while (cont<2);
        System.out.println("Eliminar un libro por el titulo:");
        busqueda=entrada.nextLine();
        if (biblioteca.eliminarLibroPorTitulo(busqueda)){
            System.out.println("Libro eliminado correctamente");
        }else {
            System.out.println("El libro no ha sido eliminado");
        }
        biblioteca.mostrarTodos();
    }
}
