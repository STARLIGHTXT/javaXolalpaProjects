import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Empleado>listaemp=new ArrayList<>(listaEmpleados());
        //1.-Filtrar empleados con salario mayor a 2800 y antiguedad >=3
        System.out.println("=====Filtrar empleados con salario mayor a 2800 y antiguedad >=3=====");
        listaemp.stream().filter(n->n.getSalario()>2800 && n.getAntiguedad()>=3)
                .forEach(System.out::println);
        //2.-Obtener una lista con los nombres de los empleados que cumplen  con la condicion anterior
        System.out.println("=====Lista empleados que cumplen la condicion anterior=====");
        listaemp.stream().filter(n->n.getSalario()>2800 && n.getAntiguedad()>=3)
                .forEach(n->System.out.println("Nombre:"+n.getNombre()));
        //3.-Obtener salario de mayor a menor
        System.out.println("=====Obtener salario de mayor a menor=====");
        listaemp.stream().sorted(Comparator.comparing(Empleado::getSalario)
                .reversed())
                .forEach(System.out::println);
        //4.-Moatrar el empleado con mayor antiguedad
        System.out.println("=====Empleado con mayor antiguedad=====");
        listaemp.stream().max(Comparator.comparing(Empleado::getAntiguedad))
                .ifPresent(s->System.out.println(s.getNombre()));
        //5.-Buscar empleado por nombre
        System.out.println("=====BUSCAR POR NOMBRE=====");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingresa el nombre del empleado:");
        var nombre=entrada.nextLine();
        Optional<Empleado>empleadoPorNombre=buscaEmpleadoPorNombre(listaemp,nombre);
        if (empleadoPorNombre.isPresent()){
            Empleado nuevoEmp=empleadoPorNombre.get();
            System.out.println("Empleado encontrado: "+nuevoEmp.getNombre()+" Salario: "+nuevoEmp.getSalario()+" Antiguedad: "+nuevoEmp.getAntiguedad());
        }
    }
    //metodos
    private static Optional<Empleado> buscaEmpleadoPorNombre(List<Empleado> lista,String nombre) {
        return lista.stream().filter(n->n.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }
    private static List<Empleado>listaEmpleados(){
        List<Empleado>listaempleadosInterna= Arrays.asList(
                new Empleado("Ana", 3500.0, 5),
                new Empleado("Luis", 3200.0, 3),
                new Empleado("Carlos", 2800.0, 2),
                new Empleado("Marta", 3000.0, 4),
                new Empleado("Pedro", 2600.0, 6),
                new Empleado("Laura", 2400.0, 1),
                new Empleado("José", 3800.0, 7),
                new Empleado("Sofía", 2700.0, 3)
        );
        return listaempleadosInterna;
    }
}