import java.util.ArrayList;
import java.util.Scanner;

public class PruebaHotel {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Reserva>reservas=new ArrayList<>();
        ArrayList<Habitacion>habitaciones=new ArrayList<>();
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar habitación
                    
                    2.-Mostrar habitaciones
                    
                    3.-Crear reserva (pedir número, cliente, noches)
                    
                    4.-Cancelar reserva (por ID)
                    
                    5.-Mostrar reservas activas
                    
                    6.-Calcular ingresos totales
                    
                    7.-Salir""");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR HABITACION=====");
                    System.out.println("Ingresa el numero de la habitacion:");
                    var numero=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa el tipo de habitacion:");
                    var tipo=entrada.nextLine();
                    System.out.println("Ingresa el precio por noche:");
                    var precio=Double.parseDouble(entrada.nextLine());
                    Habitacion nuevaHbitacion=new Habitacion(numero,tipo,precio);
                    GestionHotel.agregarHabitacion(habitaciones,nuevaHbitacion);
                }
                case 2->{
                    System.out.println("=====MOSTRAR HABITACIONES=====");
                    GestionHotel.mostrarHabitaciones(habitaciones);
                }
                case 3->{
                    System.out.println("=====CREAR RESERVA=====");
                    System.out.println("Ingresa el numero de habitacion:");
                    var numero=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa el nombre del cliente:");
                    String nombre = entrada.nextLine();
                    System.out.println("Ingresa la cantidad de noches:");
                    var noches= Integer.parseInt(entrada.nextLine());
                    boolean reservaImprimirRes=GestionHotel.crearReserva(reservas,habitaciones,numero,nombre,noches);
                    if (reservaImprimirRes){
                        System.out.println("Reserva creada con exito");
                    }else {
                        System.out.println("La reserva no se ha creado...");
                    }
                }
                case 4->{
                    System.out.println("=====CANCELAR RESERVA=====");
                    System.out.println("Ingresa el id de tu reserva:");
                    var id=Integer.parseInt(entrada.nextLine());
                    boolean cancelarReservaImprimir=GestionHotel.cancelarReserva(reservas,id);
                    if (cancelarReservaImprimir){
                        System.out.println("Reserva cancelada con exito...");
                    }else {
                        System.out.println("No ha sido posible cancelar su reserva...");
                    }
                }
                case 5->{
                    System.out.println("=====MOSTRAR RESERVAS ACTIVAS=====");
                    GestionHotel.mostrarReservasActivas(reservas);
                }
                case 6->{
                    System.out.println("=====CALCULAR INGRESOS TOTALES=====");
                    double ingresosTotales=GestionHotel.calcularIngresosTotales(habitaciones,reservas);
                    System.out.println(ingresosTotales);
                }
                case 7->{
                    System.out.println("SALIENDO...");
                }
                default -> {
                    System.out.println("Numero ingresado fuera de rango");
                }
            }

        }while (estado!=7);
    }
}
