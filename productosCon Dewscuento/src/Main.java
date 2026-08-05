import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Estudiante> listaEstudiantes = Arrays.asList(
                new Estudiante("Ana", 20, 8.5, "1°A"),
                new Estudiante("Luis", 17, 9.5, "2°B"),
                new Estudiante("Carlos", 14, 6.5, "1°B"),
                new Estudiante("Marta", 45, 5.5, "1°B"),
                new Estudiante("Pedro", 11, 4.5, "1°A"),
                new Estudiante("Laura", 22, 6.3, "2°B"),
                new Estudiante("José", 27, 8.0, "2°A"),
                new Estudiante("Sofía", 21, 7.5, "1°B"),
                new Estudiante("Mario", 29, 8.5, "2°A"),
                new Estudiante("Adrian", 18, 8.5, "2°B")
        );
        //1.-Ordenar los estudiantes de mayor a menor
        System.out.println("ESTUDIANTES DE ");
        List<Estudiante> mayorAmenor = new ArrayList<>(listaEstudiantes);
        mayorAmenor.sort(Comparator.comparing(Estudiante::getEdad).reversed());
        mayorAmenor.forEach(System.out::println);

        System.out.println();
        //2.-Ordenar por curso y luego por promedio
        System.out.println("=====ORDENAR POR CURSO , LUEGO POR PROMEDIO=====");
        mayorAmenor.stream().sorted(Comparator.comparing(Estudiante::getCurso)
                        .thenComparing(Estudiante::getPromedio))
                .forEach(System.out::println);
        //3.-Filtrar estudiantes con promedio mayor o igual a 7.0
        System.out.println("=====FILTRANDO ESTUDIANTES CON PROMEDIO MAYOR A 7.0=====");
        mayorAmenor.stream().filter(est -> est.getPromedio() >= 7.0)
                .forEach(System.out::println);
        //4.-Filtrar estudiantes que sean del curso 1°A O 2°B
        System.out.println("=====FILTRADO POR CURSO 1°A O 2°B=====");
        listaEstudiantes.stream().filter(m -> m.getCurso()
                        .equals("1°A") || m.getCurso().equals("2°B"))
                .forEach(System.out::println);
        //5.-Mostrar los nombres de los estudiantes  que tengan una a wn su nombre  sin importar mayusculas
        System.out.println("=====NOMBRES CON ALMENOS UNA A=====");
        listaEstudiantes.stream().filter(m->m.getNombre().toLowerCase().contains("a")).forEach(System.out::println);
    }
}
