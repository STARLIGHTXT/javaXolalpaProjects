import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<Persona>nuevaPersona=new ArrayList<>();
        List<Empleado>nuevoEmpleado=new ArrayList<>();
        Persona nuevaPersonaImprimir=new Persona();
        Empleado nuevoEmpleadoImprimir=new Empleado();
        nuevaPersona.add(new Persona("Carlos",26));
        nuevaPersona.add(new Persona("Juan",18));
        nuevoEmpleado.add(new Empleado("Daniela",28,1500));
        nuevoEmpleado.add(new Empleado("María",26,4500));
        System.out.println("Lista de personas:");
        nuevaPersonaImprimir.imprimirNombres(nuevaPersona);
        System.out.println("Lista de empleados:");
        nuevoEmpleadoImprimir.imprimirNombres(nuevoEmpleado);
    }
}
