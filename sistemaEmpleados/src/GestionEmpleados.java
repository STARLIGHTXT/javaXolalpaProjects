import java.util.ArrayList;

public class GestionEmpleados {
    static boolean  agregarEmpleado(ArrayList<Empleado> lista,Empleado e){
        for (Empleado empleado : lista) {
            if (empleado.getId() == e.getId()) {
                System.out.println("Empleado duplicado , no puede agregarse");
                return false;
            }
        }
        lista.add(e);
        System.out.println("Empleado agregado correcxtamente...");
        return true;
    }
    static void mostrarTodos(ArrayList<Empleado> lista){
        for (Empleado list: lista){
            list.mostrarInfo();
        }
    }
    static Empleado buscarPorId(ArrayList<Empleado> lista, int id){
        for (Empleado empleado : lista) {
            if (empleado.getId() == id) {
                return empleado;
            }
        }
        return null;
    }
    static boolean eliminarPorId(ArrayList<Empleado> lista,int id){
        if (buscarPorId(lista,id)!=null){//verifica que el empleado existe
            for (int i=0; i< lista.size();i++){//recorrer el arreglo para encontrar el id
                if (lista.get(i).getId()==id){
                    lista.remove(i);
                    return true;
                }
            }
        }
        return false;
    }
    static double calcularNominaTotal(ArrayList<Empleado> lista){
        double suma=0;
        for (Empleado list: lista){
        suma+=list.calcularSueldo();
        }
        return suma;
    }
}
