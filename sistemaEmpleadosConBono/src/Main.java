import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        System.out.println("=====EMPLEADOS=====");
        List<Empleado>listaEmple=new ArrayList<>(listaEmpleados());
        for (Empleado e:listaEmple){
            System.out.println("ID: "+e.getIdEmpleado()+" Nombre: "+e.getNombre());
        }
        System.out.println("Ingresa el id del empleado a buscar:");
        int id=Integer.parseInt(entrada.nextLine());
        Optional<Empleado>empleadoEncontrado=buscarEmpleado(listaEmple,id);
        if (empleadoEncontrado.isPresent()){
            Empleado e=empleadoEncontrado.get();
            System.out.println("Empleado encontrado: "+" Id."+e.getIdEmpleado()+" Nombre: "+e.getNombre());
            Optional<Double>bono=obtenerBono(e);
            if (bono.isPresent()){
                System.out.println("Bono:"+bono.get());
            }else {
                System.out.println("Sin bono");
            }
        }else {
            System.out.println("Empleado no encontrado");
        }
    }

    private static Optional<Double> obtenerBono(Empleado e) {
        return Optional.ofNullable(e.getBono());
    }

    private static Optional<Empleado> buscarEmpleado(List<Empleado>lista,int id) {
        return lista.stream().filter(e->e.getIdEmpleado()==id).findFirst();
    }

    private static List<Empleado> listaEmpleados(){
        List<Empleado>nuevoEmp= Arrays.asList(
                new Empleado("Carlos Gómez", 25000.0, 3500.0),
                new Empleado("María López", 18000.0, null),          // Sin bono
                new Empleado("Juan Martínez", 32000.0, 5000.0),
                new Empleado("Ana Rodríguez", 22000.0, null),        // Sin bono
                new Empleado("Luis Fernández", 15000.0, 1500.0),
                new Empleado("Sofía Pérez", 28000.0, 4000.0),
                new Empleado("Diego Sánchez", 19500.0, null),        // Sin bono
                new Empleado("Laura Torres", 40000.0, 7500.0),
                new Empleado("Javier Ramírez", 16000.0, null),      // Sin bono
                new Empleado("Elena Morales", 27000.0, 3000.0)
        );
        return nuevoEmp;
    }
}
