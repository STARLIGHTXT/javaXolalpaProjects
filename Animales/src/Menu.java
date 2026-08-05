import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Animal>lista = new ArrayList<>();
        int estado=0;
        while (estado!=6){
            System.out.println("""
                    1.-Agregar perro
                    2.-Agregar gato
                    3.-Agregar vaca
                    4.-Mostrar todos los animales
                    5.-Hacer que todos emitan su sonido
                    6.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (IllegalArgumentException e){
                System.out.println("El valor ingresado no es un numero: "+e);
                estado=0;
                continue;
            }
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR PERRO=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre =entrada.nextLine();
                    System.out.println("Ingresa la edad:");
                    var edad=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa la raza:");
                    var raza= entrada.nextLine();
                    //Animal perro=new Perro(nombre,edad,raza);
                    Perro perro=new Perro(nombre,edad,raza);
                    var perroAgregado=GestionAnimales.agregarAnimal(lista,perro);
                    if (perroAgregado){
                        System.out.println("Perro agregado correctamente");
                    }else {
                        System.out.println("El perro no ha podido ser agregado...");
                    }
                }
                case 2->{
                    System.out.println("=====AGREGAR GATO=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre =entrada.nextLine();
                    System.out.println("Ingresa la edad:");
                    var edad=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa el color:");
                    var color=entrada.nextLine();
                    Gato gato=new Gato(nombre,edad,color);
                    var gatoAgregado=GestionAnimales.agregarAnimal(lista,gato);
                    if (gatoAgregado){
                        System.out.println("Gato agregado correctamente");
                    }else {
                        System.out.println("No se pudo agregar el gato...");
                    }
                }
                case 3->{
                    System.out.println("=====AGREGAR VACA=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre =entrada.nextLine();
                    System.out.println("Ingresa la edad:");
                    var edad=Integer.parseInt(entrada.nextLine());
                    Vaca vaca = new Vaca(nombre,edad);
                    var vacaAgregada=GestionAnimales.agregarAnimal(lista,vaca);
                    if (vacaAgregada){
                        System.out.println("Vaca agregada correctamente...");
                    }else {
                        System.out.println("No se pudo agregar la vaca...");
                    }
                }
                case 4->{
                    System.out.println("=====MOSTRAR TODOS LOS ANIMALES");
                    GestionAnimales.mostrarTodos(lista);
                }
                case 5->{
                    System.out.println("====HACER QUE TODOS EMITAN SU SONIDO=====");
                    GestionAnimales.hacerSonidoATodos(lista);
                }
                case 6-> System.out.println("Salir...");
                default -> System.out.println("Error,valor ingresado fuera de rango...");
            }
        }
    }
}
