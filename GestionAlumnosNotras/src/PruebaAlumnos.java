import java.util.ArrayList;
import java.util.Scanner;

public class PruebaAlumnos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var estado=0;
        ArrayList<Alumno> listaAlumnos = new ArrayList<>();
        do {
            System.out.println("""
                    1. Agregar alumno
                    2. Mostrar todos
                    3. Mostrar aprobados
                    4. Calcular promedio
                    5. Eliminar por nombre
                    6. Salir""");
            System.out.println("Ingresa la opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR ALUMNO=====");
                    System.out.println("Ingresa el nombre del alumno:");
                    var nombre= entrada.nextLine();
                    System.out.println("Ingresa la nota:");
                    var nota= Double.parseDouble(entrada.nextLine());
                    Alumno alumno=new Alumno(nombre,nota);
                    if (GestionarAlumnos.agregarAlumno(listaAlumnos,alumno)){
                        System.out.println("Alumno registrado correctamente");
                    }else {
                        System.out.println("Nombre duplicado");
                    }
                    break;
                }
                case 2->{
                    System.out.println("=====MOSTRAR TODO=====");
                    GestionarAlumnos.mostrarTodos(listaAlumnos);
                    break;
                }
                case 3->{
                    System.out.println("=====MOSTRAR APROBADOS=====");
                    GestionarAlumnos.mostrarAprobados(listaAlumnos);
                    break;
                }
                case 4->{
                    System.out.println("=====CALCULAR PROMEDIO=====");
                    System.out.println(GestionarAlumnos.calcularPromedio(listaAlumnos));
                    break;
                }
                case 5->{
                    System.out.println("=====ELIMINAR POR NOMBRE=====");
                    System.out.println("Ingresa el nombre que desees eliminar:");
                    var nombre=entrada.nextLine();
                    if (GestionarAlumnos.eliminarPorNombre(listaAlumnos,nombre)){
                        System.out.println("Nombre removido correctamente");
                    }else {
                        System.out.println("Nombre no eliminado o no encontrado");
                    }
                    break;
                }
                case 6->{
                    System.out.println("Saliendo...");
                    break;
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango...");
                }
            }
        }while (estado!=6);
    }
}
