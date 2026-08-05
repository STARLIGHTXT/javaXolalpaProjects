import java.util.ArrayList;
import java.util.Scanner;

public class PruebaAnimales {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Animal>lista=new ArrayList<>();
        var estado =0;
        do {
            System.out.println("""
                    1.-Agregar perro (pedir nombre)
                    
                    2.-Agregar gato (pedir nombre)
                    
                    3.-Mostrar todos los animales
                    
                    4.-Hacer que todos los animales emitan su sonido
                    
                    5.-Salir""");
            System.out.println("Ingrese la opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR PERRO=====");
                    System.out.println("Ingresa el nombre del perro:");
                    var nombre= entrada.nextLine();
                    Perro perro=new Perro(nombre);
                    GestionAnimales.agregarAnimal(lista,perro);
                    break;
                }
                case 2->{
                    System.out.println("=====AGREGAR GATO=====");
                    System.out.println("Ingresa el nombre del gato:");
                    var nombre= entrada.nextLine();
                    Gato gato=new Gato(nombre);
                    GestionAnimales.agregarAnimal(lista,gato);
                    break;
                }
                case 3->{
                    System.out.println("=====MOSTRAR TODOS LOS ANIMALES=====");
                    GestionAnimales.mostrarTodos(lista);
                    break;
                }
                case 4->{
                    System.out.println("=====TODOS LOS ANIMALES HACEN SONIDO=====");
                    GestionAnimales.hacerSonarTodos(lista);
                    break;
                }
                case 5->{
                    System.out.println("=====SALIENDO=====");
                    break;
                }
                default -> {
                    System.out.println("Fuera de rango...");
                    break;
                }
            }
        }while (estado!=5);
    }
}
