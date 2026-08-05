import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Empleados>listaEmpleados=Arrays.asList(
                new Empleados("Ana","IT",3500.0,5),
                new Empleados("Carlos", "Finanzas", 2800.0, 3),
                new Empleados("Marta", "Recursos Humanos", 2200.0, 8),
                new Empleados("Luis", "IT", 4100.0, 6),
                new Empleados("Sofía", "Ventas", 1900.0, 2),
                new Empleados("Jorge", "Marketing", 2500.0, 4),
                new Empleados("Elena", "IT", 3800.0, 1),
                new Empleados("Diego", "Finanzas", 3100.0, 7),
                new Empleados("Lucía", "Ventas", 2300.0, 3),
                new Empleados("Roberto", "Marketing", 2900.0, 10),
                new Empleados("Valeria", "Recursos Humanos", 2600.0, 2)
        );
        //1.-Ordena empleados por salario de mayor a menor
        System.out.println("=====ORDEN DE EMPLEADOS POR SALARIO DE MAYOR A MENOR=====");
        List<Empleados>ordenaEmpelados=new ArrayList<>(listaEmpleados);
        ordenaEmpelados.stream().sorted(Comparator.comparing(Empleados::getSalario).reversed()).forEach(System.out::println);
        System.out.println();
        System.out.println();
        //2.-Ordenar por departamento y luego por antiguedad(De mayor a menor)
        System.out.println("=====ORDEN POR DEPARTAMENTO Y LUEGO POR ANTIGUEDAD=====");
        ordenaEmpelados.stream()
                .sorted(Comparator.comparing(Empleados::getDepartamento)
                        .thenComparing(Empleados::getSalario).reversed())
                .forEach(System.out::println);
        //3.-Filtrar empleados con salario mayor a 2800
        System.out.println("=====EMPLEADOS CON SALARIO MAYOR A 2800=====");
        ordenaEmpelados.stream().filter(m->m.getSalario()>2800).forEach(System.out::println);
        //4.-Filtrar empleados del departamento IT o Ventas
        System.out.println("=====FILTRAR EMPLEADOS DE VENTAS E IT=====");
        listaEmpleados.stream().filter(m->m.getDepartamento().equals("IT")||m.getDepartamento().equals("Ventas"))
                .forEach(System.out::println);
        //5.-Mostrar los empleados cuyo nombre contenga la letra "a"
        System.out.println("=====EMPLEADOS CON LA LETRA A EN SU NOMBRE=====");
        listaEmpleados.stream().filter(m->m.getNombre().toLowerCase().contains("a")).forEach(System.out::println);
    }
}
