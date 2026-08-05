import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Empleado>lista=new ArrayList<>(listaEmpleados());
        System.out.println("=====AGRUPAR EMPLEADOS POR PROYECTO=====");
        Map<String, Optional<String>>agruparPorProyecto=lista.stream().collect(Collectors.toMap(Empleado::getNombre,e->Optional.ofNullable(e.getProyecto())));
        agruparPorProyecto.forEach((nombreEmp,proyecto)->{
            System.out.println("Nombre del empleado: "+nombreEmp);
            if (proyecto.isPresent()){
                var p=proyecto.get();
                System.out.println("Proyecto : "+p);
            }else {
                System.out.println("Sin proyecto");
            }
        });
        System.out.println("=====CALCULAR EL SALARIO PROMEDIO POR PROYECTO=====");
        Map<Optional<String>,Double>salarioProm=lista.stream().collect(Collectors.groupingBy(e->Optional.ofNullable(e.getProyecto()),Collectors.averagingDouble(Empleado::getSalario)));
        salarioProm.forEach((proyecto,salario)->{
            if (proyecto.isPresent()){
                String p= proyecto.get();
                System.out.println("Nombre del proyecto: "+p+ " Salario: $"+salario);
            }else {
                System.out.println("Nombre del proyecto: Sin proyecto... Salario: $"+salario);
            }
        });
        System.out.println("=====OBTENER EL EMPLEADO CON MAYOR SALARIO POR PROYECTO=====");
        Map<String,Optional<Empleado>>empleadoConMayorSalario=lista.stream().collect(Collectors.groupingBy(e->Optional.ofNullable(e.getProyecto()).orElse("Sin proyecto"),Collectors.maxBy(Comparator.comparing(Empleado::getSalario))));
        empleadoConMayorSalario.forEach((proyecto,empleadoSalario)->{
            if (empleadoSalario.isPresent()){
                Empleado e=empleadoSalario.get();
                System.out.println("Proyecto: "+proyecto);
                System.out.println("Empleado con mayor salario: "+e);
            }else {
                System.out.println("Sin proyecto..."+empleadoSalario);
            }
        });
        System.out.println("=====CONTAR CUANTOS EMPLEADOS HAY POR PROYECTO=====");
        Map<Optional<String>,Long>conteoEmpleados=lista.stream().collect(Collectors.groupingBy(e->Optional.ofNullable(e.getProyecto()),Collectors.counting()));
        conteoEmpleados.forEach((proy,emp)->{
            if (proy.isPresent()){
                String p= proy.get();
                System.out.println("Nombre proyecto : "+p+" Numero empleados : "+emp);
            }else {
                System.out.println("Sin proyecto...  Numero de empleados: "+emp);
            }
        });
        System.out.println("=====PROYECTO CON MAYOR GASTO EN SALARIOS=====");
        Map<Optional<String>,Double>proyectoMasCaro=lista.stream().collect(Collectors.groupingBy(e->Optional.ofNullable(e.getProyecto()),Collectors.summingDouble(Empleado::getSalario)));
        proyectoMasCaro.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(e->{
            if (e.getKey().isPresent()){
                String s=e.getKey().get();
                System.out.println("Proyecto: "+s+" Gasto: $"+e.getValue());
            }else {
                System.out.println("Sin proyecto con gasto de  $"+e.getValue());
            }
        });
    }
    private static List<Empleado>listaEmpleados(){
        List<Empleado>lista =Arrays.asList(
                new Empleado("Ana", "IT", 3500.0, 5, "Alpha"),
                new Empleado("Luis", "IT", 3200.0, 3, "Beta"),
                new Empleado("Carlos", "Ventas", 2800.0, 2, "Gamma"),
                new Empleado("Marta", "Ventas", 3000.0, 4, "Gamma"),
                new Empleado("Pedro", "RRHH", 2600.0, 6, null),
                new Empleado("Laura", "RRHH", 2400.0, 1, null),
                new Empleado("José", "IT", 3800.0, 7, "Alpha"),
                new Empleado("Sofía", "Ventas", 2700.0, 3, "Beta")
        );
        return lista;
    }
}
