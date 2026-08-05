import java.util.ArrayList;

public class GestionHotel {
    public static boolean agregarHabitacion(ArrayList<Habitacion> habitaciones, Habitacion h) {
        for (Habitacion habit : habitaciones) {
            if (habit.getNumero() == h.getNumero()) {
                return false;
            }
        }
        habitaciones.add(h);
        return true;
    }
    public static void mostrarHabitaciones(ArrayList<Habitacion>habitaciones){
        if (habitaciones.isEmpty()){
            System.out.println("Aun no hay habitaciones registarada");
        }else {
            for (Habitacion habit: habitaciones){
                habit.mostrarInfo();
            }
        }
    }
    static Habitacion buscarHabitacionPorNumero(ArrayList<Habitacion> habitaciones, int numero) {
        for (Habitacion habit : habitaciones) {
            if (habit.getNumero() == numero) {
                return habit;
            }
        }
        return null;
    }
    public static boolean existeReservaActiva(ArrayList<Reserva>reservas,int numeroHabitacion){
        for (Reserva reserv:reservas){
            if (reserv.getNumeroHabitacion()==numeroHabitacion){
                return true;
            }
        }
        return false;
    }
    public static boolean crearReserva(ArrayList<Reserva>reservas,ArrayList<Habitacion>habitaciones,int numeroHabitacion,String cliente,int noches){
        Habitacion busquedaHabitacion=buscarHabitacionPorNumero(habitaciones,numeroHabitacion);
       boolean reservaActiva=existeReservaActiva(reservas,numeroHabitacion);
       if (busquedaHabitacion==null){
           return false;
       }else if (busquedaHabitacion!= null && reservaActiva){
           return false;
       }else {
           Reserva reserva1 = new Reserva(numeroHabitacion,cliente,noches);
           reservas.add(reserva1);
           return true;
       }
    }
    public static boolean cancelarReserva(ArrayList<Reserva>reservas,int idReserva){
        //Practicando las 2 formas de eliminar el objeto correspondiente a la reserva
        //Eliminando reserva con for normal
        for (int i=0;i<reservas.size();i++){
            if (reservas.get(i).getIdReserva()==idReserva){
                reservas.remove(i);
                return true;
            }
        }
        //Eliminando reserva con for-each
//        Reserva eliminarReserva=null;
//        for (Reserva reserv:reservas){
//            if (reserv.getIdReserva()==idReserva){
//                eliminarReserva=reserv;
//                break;
//            }
//        }
//        if (eliminarReserva!=null){
//            reservas.remove(eliminarReserva);
//            return true;
//        }
        return false;
    }
    public static void mostrarReservasActivas(ArrayList<Reserva>reservas){
        if (reservas.isEmpty()){
            System.out.println("Aun no hay reservas activas");
        }else {
            for (Reserva reserve : reservas){
                reserve.mostrarReserva();
            }
        }
    }
    public static double calcularIngresosTotales(ArrayList<Habitacion> habitaciones,ArrayList<Reserva>reservas){
        //lo que tengo que hacer es extraer el numero de habitacion y compararlo con los de las reservas , si son iguales
        //entonces hay reserva activa , si es aí entonces  tengo que estraer el precio por noche  de Habitacion y la cantidad de noches de Reserva y
        //multiplicarlos , luego esa cantidad guardarla en una variable y todo eso en un ciclo for para cada reserva activa
        double sumaTotal=0.0;
        for (Reserva reserv : reservas){
            Habitacion hab = buscarHabitacionPorNumero(habitaciones,reserv.getNumeroHabitacion());
            if (hab!=null){
                double costoReserva=hab.getPrecioPorNoche()*reserv.getNoches();
                sumaTotal+=costoReserva;
            }
        }
        return sumaTotal;
    }
}
