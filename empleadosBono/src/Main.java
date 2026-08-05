import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Empleado>lista=new ArrayList<>(listaEmpleados());
        System.out.println("=====FILTRAR EMPLEADOS CON SALARIO MAYOR A 2800 Y DE ANTIGUEDAD >=3");
        lista.stream().filter(e->e.getSalario()>2800 && e.getAntiguedad()>=3).forEach(System.out::println);
        System.out.println("=====OBTENER LISTA DE NOMBRES DE EMPLEADOS QUE TENGAN BONO=====");
        lista.stream().filter(l-> Optional.ofNullable(l.getBono()).isPresent()).map(Empleado::getNombre).forEach(System.out::println);
        System.out.println("=====ORDENAR EMPLEADOS POR DEPARTAMENTO Y LUEGO POR SALARIO DE MAYOR A MENOR=====");
        lista.stream().sorted(Comparator.comparing(Empleado::getDepartamento).thenComparing(Empleado::getSalario).reversed()).forEach(System.out::println);
        System.out.println("=====MOSTRAR EL EMPLEADO CON EL SALARIO TOTAL MAS ALTO=====");
        lista.stream().max(Comparator.comparing(Empleado::getSalarioTotal)).ifPresent(System.out::println);
        System.out.println("=====BUSCAR UN EMPLEADO POR NOMBRE CON Optional=====");
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el nombre:");
        var nombre=entrada.nextLine();
        Optional<Empleado>busquedaEmpleado=buscarEmpleadoPorNombre(lista,nombre);
        if (busquedaEmpleado.isPresent()){
            Empleado e=busquedaEmpleado.get();
            if (e.getBono()!=null){
                System.out.println("Nomnre: "+e.getNombre()+" Salario total: "+e.getSalarioTotal());
            }else {
                System.out.println("Nombre: "+e.getNombre()+" Salario sin bono: "+e.getSalario());
            }
        }
    }

    private static Optional<Empleado> buscarEmpleadoPorNombre(List<Empleado>lista,String nombre) {
        return lista.stream().filter(n->n.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }

    private static List<Empleado>listaEmpleados(){
        return Arrays.asList(
                new Empleado(5, 1500.0, "Sistemas", "Carlos", 25000.0),
                new Empleado(2, null, "Sistemas", "Ana", 18000.0),
                new Empleado(8, 3000.0, "Ventas", "Luis", 30000.0),
                new Empleado(1, null, "Ventas", "Maria", 12000.0),
                new Empleado(4, 800.0, "Recursos Humanos", "Jorge", 20000.0),
                new Empleado(10, 5000.0, "Gerencia", "Laura", 50000.0),
                new Empleado(3, 1200.0, "Sistemas", "Pedro", 22000.0),
                new Empleado(6, null, "Finanzas", "Sofia", 28000.0),
                new Empleado(0, null, "Recursos Humanos", "Diego", 11000.0),
                new Empleado(7, 2500.0, "Finanzas", "Elena", 32000.0)
        );
    }
}
