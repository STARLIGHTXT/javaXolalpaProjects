import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Empleado>lista=new ArrayList<>(listaEmpleados());
        System.out.println("=====FILTRAR EMPLEADOS CON SALARIO >2800 Y ANTIGUEDAD >=3 =====");
        lista.parallelStream().filter(l->l.getSalario()>2800 && l.getAntiguedad()>=3).forEach(System.out::println);
        System.out.println("=====CALCULAR EL SALARIO PROMEDIO DE LOS EMPLEADOS DEL DEPARTAMENTO DE IT =====");
        lista.parallelStream().filter(l->l.getDepartamento().equalsIgnoreCase("IT")).mapToDouble(Empleado::getSalario).average().ifPresent(l->System.out.println("Promedio salarial: $"+l));
        System.out.println("=====OBTENER EL EMPLEADO CON MAYOR SALARIO USANDO OPTIONAL=====");
        lista.parallelStream().max(Comparator.comparing(Empleado::getSalario)).ifPresent(System.out::println);
        System.out.println("=====AGRUPAR EMPLEADOS POR PROYECTO(LOS QUE NO TIENEN PROYECTO DEBEN IR EN UNA LISTA APARTR)=====");
        Map<String,List<Empleado>> empleadosPorProyecto=lista.parallelStream().collect(Collectors.groupingBy(e->e.getProyecto()==null? "Sin proyecto":e.getProyecto()));
        empleadosPorProyecto.forEach((proyecto,empleados)->{
            System.out.println("Proyecto: "+proyecto);
            empleados.forEach(e->System.out.println("- "+e.getNombreEmpleado()));
        });
        System.out.println("=====LISTA DE EMPLEADOS SIN PROYECTO=====");
        Map<String,List<Empleado>>empleadosSinProyecto=lista.parallelStream().collect(Collectors.groupingBy(e-> (e.getProyecto()==null ? "Sin proyecto" :"Proyecto incluido en otra lista")));
        empleadosSinProyecto.forEach((proyecto,empleado)->{
            System.out.println("Proyecto: "+proyecto);
            empleado.forEach(System.out::println);
        });
        System.out.println("=====SALARIO TOTAL POR DEPARTAMENTO Y MOSTRAR EL DEPARTAMENTO CON MAYOR GASTO EN SALARIOS=====");
        Map<String,Double>salarioPorDepartamento=lista.parallelStream().collect(Collectors.groupingBy(Empleado::getDepartamento,Collectors.summingDouble(Empleado::getSalario)));
        salarioPorDepartamento.forEach((departamento,salario)->{
            System.out.println("Departamento: "+departamento+" Salario Total: "+salario);
        });
        System.out.println("Departamento con mayor gasto:");
       salarioPorDepartamento.entrySet().parallelStream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);
    }
    private static List<Empleado> listaEmpleados(){
        List<Empleado>lista= Arrays.asList(
                new Empleado("Ana", "IT", 3500.0, 5, "Alpha"),
                new Empleado("Luis", "IT", 3200.0, 3, "Beta"),
                new Empleado("Carlos", "Ventas", 2800.0, 2, "Gamma"),
                new Empleado("Marta", "Ventas", 3000.0, 4, "Gamma"),
                new Empleado("Pedro", "RRHH", 2600.0, 6, null),
                new Empleado("Laura", "RRHH", 2400.0, 1, null),
                new Empleado("José", "IT", 3800.0, 7, "Alpha"),
                new Empleado("Sofía", "Ventas", 2700.0, 3, "Beta")
        );
        return  lista;
    }
}
