import java.util.ArrayList;
import java.util.Scanner;

public class PruebaBiblioteca {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Libro>lista=new ArrayList<>();
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar libro
                    2.-Mostrar todos
                    3.-Mostrar disponibles
                    4.-Buscar libro por título
                    5.-Prestar libro
                    6.-Devolver libro
                    7.-Salir""");
            System.out.println("Ingresa la opicion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR LIBRO=====");
                    System.out.println("Ingresa el autor:");
                    var autor=entrada.nextLine();
                    System.out.println("Ingresa el titulo del libro:");
                    var titulo=entrada.nextLine();
                    Libro libro =new Libro(titulo,autor);
                    GestionBiblioteca.agregarLibro(lista,libro);
                    break;
                }
                case 2->{
                    System.out.println("=====MOSTRAR TODOS=====");
                    GestionBiblioteca.mostrarTodos(lista);
                    break;
                }
                case 3->{
                    System.out.println("=====MOSTRAR DISPONIBLES=====");
                    GestionBiblioteca.mostrarDisponibles(lista);
                    break;
                }
                case 4->{
                    System.out.println("=====BUSCAR LIBRO POR TITULO=====");
                    System.out.println("Ingresa el titulo del libro:");
                    var tituloLibro=entrada.nextLine();
                    System.out.println(GestionBiblioteca.buscarPorTitulo(lista,tituloLibro));
                    break;
                }
                case 5->{
                    System.out.println("=====PRESTAR LIBRO=====");
                    System.out.println("Ingresa el nombre del libro:");
                    var nombreLibro=entrada.nextLine();
                    GestionBiblioteca.prestarLibro(lista,nombreLibro);
                    break;
                }
                case 6->{
                    System.out.println("=====DEVOLVER LIBRO=====");
                    System.out.println("Ingresa el nombre del libro a devolver:");
                    var devolverLibro=entrada.nextLine();
                    GestionBiblioteca.devolverLibro(lista,devolverLibro);
                    break;
                }
                case 7->{
                    System.out.println("SALIENDO...");
                    break;
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango");
                    break;
                }
            }
        }while (estado!=7);
    }
}
