import java.util.ArrayList;

public class GestionarAlumnos{
    static boolean agregarAlumno(ArrayList<Alumno> lista, Alumno nuevo){
        for (Alumno alumn: lista){
            if (alumn.getNombre().equalsIgnoreCase(nuevo.getNombre())){
                System.out.println("El alumno ya se encuentra registrado");
                return false;
            }
        }
        lista.add(nuevo);
        return true;
    }
    static void mostrarTodos(ArrayList<Alumno> lista){
        if (lista.isEmpty()){
            System.out.println("No hay alumnos registrados");
        }else {
            for (Alumno alumn:lista){
                alumn.mostrarInfo();
            }
        }
    }
    static void mostrarAprobados(ArrayList<Alumno> lista){
        if (lista.isEmpty()){
            System.out.println("Aun no hay alumnos");
        }else {
            for (Alumno alumn : lista){
                if (alumn.getNota()>=6.0){
                    alumn.mostrarInfo();
                }
            }
        }
    }
    static double calcularPromedio(ArrayList<Alumno> lista){
        double suma=0.0;
        double prom=0.0;
        if (lista.isEmpty()){
            return 0.0;
        }else {
            for (Alumno alumn: lista){
                suma+=alumn.getNota();
            }
            prom=suma/lista.size();
            return prom;
        }
    }
    static boolean eliminarPorNombre(ArrayList<Alumno> lista, String nombre) {
        if (lista.isEmpty()){
            System.out.println("Aun no hay alumnos para eliminar");
        }
        else {
            for (int i=0; i< lista.size();i++){
                if (lista.get(i).getNombre().equalsIgnoreCase(nombre)){
                    lista.remove(i);
                    return true;
                }
            }
//            for (Alumno alu : lista) {
//                if (alu.getNombre().equalsIgnoreCase(nombre)) {
//                    lista.remove(alu);
//                    return true;
//                }
//            }
        }
        return false;
        }
}
