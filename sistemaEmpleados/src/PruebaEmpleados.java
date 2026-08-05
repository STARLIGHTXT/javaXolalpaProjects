import java.util.ArrayList;
import java.util.Scanner;

public class PruebaEmpleados {
    public static void main(String[] args) {
        var estado=0;
        Scanner entrada = new Scanner(System.in);
        ArrayList<Empleado> lista=new ArrayList<>();
        do {
            System.out.println("""
                    1.-Agregar empleado fijo (pedir nombre, id, sueldo)
                    
                    2.-Agregar empleado por horas (pedir nombre, id, horas, tarifa)
                    
                    3.-Mostrar todos los empleados
                    
                    4.-Buscar empleado por ID
                    
                    5.-Eliminar empleado por ID
                    
                    6.-Calcular nómina total
                    
                    7.-Salir""");
            System.out.println("Ingresa la opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR EMPLEADO FIJO=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre= entrada.nextLine();
                    System.out.println("Ingresa el Id:");
                    var id=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa el sueldo mensual:");
                    var sueldo=Double.parseDouble(entrada.nextLine());
                    EmpleadoFijo empleadoFijo = new EmpleadoFijo(nombre,id,sueldo);
                    GestionEmpleados.agregarEmpleado(lista,empleadoFijo);
                    break;
                }
                case 2->{
                    System.out.println("=====AGREGAR EMPLEADO POR HORAS=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre= entrada.nextLine();
                    System.out.println("Ingresa el Id:");
                    var id=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa las horas trabajadas:");
                    var horas=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingresa la tarifa por hora:");
                    var tarifa= Double.parseDouble(entrada.nextLine());
                    EmpleadoPorHora empleadoPorHora=new EmpleadoPorHora(nombre,id,horas,tarifa);
                    GestionEmpleados.agregarEmpleado(lista,empleadoPorHora);
                    break;
                }
                case 3->{
                    System.out.println("=====MOSTRAR TODOS LOS EMPLEADOS=====");
                    GestionEmpleados.mostrarTodos(lista);
                    break;
                }
                case 4->{
                    System.out.println("=====BUSCAR EMPLEADO POR ID=====");
                    System.out.println("Ingresa el ID:");
                    var id=Integer.parseInt(entrada.nextLine());
                    Empleado e=GestionEmpleados.buscarPorId(lista,id);
                    if (e==null){
                        System.out.println("Empleado no encontrado");
                    }else {
                        System.out.println("Empleado encontrado: ");
                        e.mostrarInfo();
                    }
                    break;
                }
                case 5->{
                    System.out.println("=====ELIMINAR EMPLEADO POR ID=====");
                    System.out.println("Ingresa el ID:");
                    var id=Integer.parseInt(entrada.nextLine());
                    if (GestionEmpleados.eliminarPorId(lista,id)){
                        System.out.println("Empleado eliminado correctamente");
                    }else {
                        System.out.println("No se ha podido eliminar...");
                    }
                    break;
                }
                case 6->{
                    System.out.println("=====CALCULAR NOMINA TOTAL=====");
                    System.out.println(GestionEmpleados.calcularNominaTotal(lista));
                    break;
                }
                case 7->{
                    System.out.println("=====SALIR=====");
                    break;
                }
                default -> {
                    System.out.println("Valor introducido fuera de rango...");
                    break;
                }
            }
        }while (estado!=7);
    }
}
