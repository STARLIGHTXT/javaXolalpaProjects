import java.util.ArrayList;
import java.util.Scanner;

public class PruebaEmpleado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var estado=0;
        ArrayList<Empleados>lista=new ArrayList<>();
        do {
            System.out.println("""
                    1.-Añade un empleado fijo
                    2.-Añade un empleado por comision
                    3.-Muestra todos los empleados
                    4.-Eliminar empleado por nombre
                    5.-salir""");
            System.out.println("Ingresa la opcion deseada:");
            try {
                estado=Integer.parseInt(entrada.nextLine());

            switch (estado) {
                case 1 -> {
                    System.out.println("=====AÑADE UN EMPLEADO FIJO=====");
                    System.out.println("Ingresa el nombre:");
                    var nombre = entrada.nextLine();
                    System.out.println("Añade el sueldo base:");
                    var sueldo = Double.parseDouble(entrada.nextLine());
                    EmpleadoFijo empleadoFijo = new EmpleadoFijo(nombre, sueldo);
                    Empleados nuevoEmpleado = EmpleadoService.agregarEmpleado(lista, empleadoFijo);
                    if (nuevoEmpleado != null) {
                        System.out.println("Empleado agregado correctamente");
                    } else {
                        System.out.println("No es posible agregar al empleado");
                    }
                }
                case 2 -> {
                    System.out.println("=====AÑADE UN EMPLEADO FIJO=====");
                    System.out.println("Ingresa el nombre");
                    var nombre = entrada.nextLine();
                    System.out.println("Ingresa el sueldo base");
                    var sueldo = Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingresa el dinero de las ventas independientes");
                    var dineroVentas = Double.parseDouble(entrada.nextLine());
                    EmpleadoPorComision empleadoPorComision = new EmpleadoPorComision(nombre, sueldo, dineroVentas);
                    EmpleadoService.agregarEmpleado(lista, empleadoPorComision);
                }
                case 3 -> {
                    System.out.println("=====MOSTRAR EMPLEADOS=====");
                    EmpleadoService.mostrarEmpleados(lista);
                }
                case 4 -> {
                    System.out.println("=====ELIMINAR EMPLEADO POR NOMBRE=====");
                    System.out.println("Ingresa el nombre del empleado");
                    var nombre = entrada.nextLine();
                    var eliminarEmpleado = EmpleadoService.eliminarEmpleadoPorNombre(lista, nombre);
                    System.out.println((eliminarEmpleado) ? "Empleado eliminado" : "No se pudo eliminar el empleado");
                }
                case 5 -> System.out.println("Salir...");
                default -> System.out.println("ERROR , valor fuera de rango...");
            }

            } catch (NumberFormatException e) {
                System.out.println("Error : formato numerico invalido, no introduzcas letras en campos de numeros.");
                estado=0;
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validacion: "+e.getMessage());
                estado=0;
            }
        }while (estado!=5);
        entrada.close();
    }
}
