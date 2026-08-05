public class Reserva {
    //ATRIBUTOS
    private final int idReserva;
    private int numeroHabitacion;
    private String nombreCliente;
    private int noches;
    private static int contadorReservas;
    //constructor
    public Reserva(int numeroHabitacion,String nombreCliente,int noches){
        this.idReserva=++contadorReservas;
        setNumeroHabitacion(numeroHabitacion);
        setNombreCliente(nombreCliente);
        setNoches(noches);
    }
    //getters y setters
    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }
    public void setNumeroHabitacion(int numeroHabitacion) {
        if (numeroHabitacion>0){
            this.numeroHabitacion = numeroHabitacion;
        }else {
            this.numeroHabitacion=0;
            System.out.println("Error en numero de habitacion...");
        }
    }
    public String getNombreCliente() {
        return nombreCliente;
    }
    public void setNombreCliente(String nombreCliente) {
        if (!nombreCliente.isEmpty()){
            this.nombreCliente = nombreCliente;
        }else {
            this.nombreCliente="ERROR NOMBRE";
            System.out.println("Error en el nombre del cliente...");
        }
    }
    public int getNoches() {
        return noches;
    }
    public void setNoches(int noches) {
        if (noches>0){
            this.noches = noches;
        }else {
            this.noches=0;
            System.out.println("Error al ingresar noches...");
        }
    }
    public int getIdReserva() {
        return idReserva;
    }
    //METODOS
    public void mostrarReserva(){
        System.out.printf("Reserva ID: %d | Habitacion: %d | Cliente: %s | Noches: %d",getIdReserva(),getNumeroHabitacion(),getNombreCliente(),getNoches());
        System.out.println();
    }
}
