import java.util.ArrayList;

public class EmpleadoService {
    public static Empleados agregarEmpleado(ArrayList<Empleados>lista,Empleados e){
        for (Empleados emp:lista){
            if (emp.getNombre().equalsIgnoreCase(e.getNombre())){
                System.out.println("El empleado ya existe...");
                return null;
            }
        }
        lista.add(e);
        return e;
    }
    public static boolean eliminarEmpleadoPorNombre(ArrayList<Empleados>lista,String e){
        Empleados eliminarElEmpleado=null;
        for (Empleados emp:lista){
            if (emp.getNombre().equalsIgnoreCase(e)){
                eliminarElEmpleado=emp;
                break;
            }
        }
        if (eliminarElEmpleado!=null){
            lista.remove(eliminarElEmpleado);
            return true;
        }
        return false;
    }
    public static void mostrarEmpleados(ArrayList<Empleados>lista){
        for (Empleados emp:lista) System.out.println(emp.toString());
    }
}
