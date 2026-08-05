import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ArrayList<Vehiculo> lista = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);
        var estado = 0;
        while (estado != 5) {
            System.out.println("""
                    1.-Agregar choche
                    2.-Agregar moto
                    3.-Mostrar todos los vehiculos
                    4.-Realizar mantenimiento a todos
                    5.-salir""");
            try {
                System.out.println("Elige la opcion deseada:");
                estado = Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error al ingresar un formato no valido:" + e);
                estado = 0;
                continue;
            }
            try {
                switch (estado) {
                    case 1 -> {
                        System.out.println("=====AGREGAR COCHE=====");
                        System.out.println("Ingresa la marca del vehiculo:");
                        var marca = entrada.nextLine();
                        System.out.println("Ingresa el modelo:");
                        var modelo = entrada.nextLine();
                        System.out.println("Ingresa el año:");
                        int anio = Integer.parseInt(entrada.nextLine());
                        System.out.println("Ingresa el numero de puertas:");
                        int numeroPuertas = Integer.parseInt(entrada.nextLine());
                        Coche miCoche = new Coche(marca, modelo, anio, numeroPuertas);
                        boolean esAgregado = GestionVehiculos.agregarVehiculo(lista, miCoche);
                        if (esAgregado) {
                            System.out.println("Carro agregado correctamente...");
                        } else {
                            System.out.println("Carro no agregado...");
                        }
                    }
                    case 2 -> {
                        System.out.println("=====AGREGAR MOTO=====");
                        System.out.println("Ingresa la marca :");
                        String marca = entrada.nextLine();
                        System.out.println("Ingresa el modelo:");
                        var model = entrada.nextLine();
                        System.out.println("Ingresa el año:");
                        int anio = Integer.parseInt(entrada.nextLine());
                        System.out.println("Ingresa la cilindrada:");
                        int cilindrada = Integer.parseInt(entrada.nextLine());
                        //aca se ve el funcionamiento del instanceof, aunque es una variable de tipo Vehiculo
                        //El objeto es de tipo Moto , es decir , una moto es un vehiculo, el instanceof se da cuenta de que
                        //nuevaMoto es un objeto de mtipo vehiculo pero lo desenmascara para darse cuenta de que  esta haciendo
                        //referencia a una Moto
                        Vehiculo nuevaMoto = new Moto(marca, model, anio, cilindrada);
                        boolean esAgregado = GestionVehiculos.agregarVehiculo(lista, nuevaMoto);
                        if (esAgregado) {
                            System.out.println("Moto agregada xcorrectamente...");
                        } else {
                            System.out.println("Moto no agregada...");
                        }
                    }
                    case 3 -> {
                        System.out.println("=====MOSTRAR TODOS LOS VEHICULOS=====");
                        GestionVehiculos.mostrarTodos(lista);
                    }
                    case 4 -> {
                        System.out.println("=====REALIZAR MANTENIMIENTO A TODOS=====");
                        GestionVehiculos.realizarMantenimientoATodos(lista);
                    }
                    case 5 -> System.out.println("SALIENDO...");
                    default -> System.out.println("Error,valor ingresado fuera de rango...");
                }
            } catch (NumberFormatException e) {
                System.out.println("Elemento ingresado en formato incorrecto...");
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validacion...");
            }
        }
    }
}
