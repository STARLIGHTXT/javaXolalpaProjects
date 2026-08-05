import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Jugadores>listaJugadores= Arrays.asList(
                new Jugadores("Ana","Delantera",12,10),
                new Jugadores("Carlos", "Mediocampista", 8, 5),
                new Jugadores("Sofía", "Defensa", 4, 2),
                new Jugadores("Mateo", "Portero", 1, 0),
                new Jugadores("Lucía", "Delantera", 9, 15),
                new Jugadores("Diego", "Mediocampista", 10, 8),
                new Jugadores("Valentina", "Defensa", 3, 1),
                new Jugadores("Javier", "Delantero", 7, 12),
                new Jugadores("Camila", "Mediocampista", 6, 4),
                new Jugadores("Santiago", "Defensa", 2, 0),
                new Jugadores("Mariana", "Delantera", 11, 9)
        );
        //1.-Ordenar jugadores por goles de mayor a menor.
        System.out.println("=====ORDENAR JUGADORES POR GOLES DE MAYOR A MENOR=====");
        List<Jugadores>jugadoresOrdenados=new ArrayList<>(listaJugadores);
        jugadoresOrdenados.stream()
                .sorted(Comparator.comparing(Jugadores::getGoles).reversed())
                .forEach(System.out::println);
        //2.-Ordenar por posición y luego por partidos jugados.
        System.out.println("=====ORDENAR POR POSICION Y LUEGO POR PARTIDOS JUGADOS=====");
        jugadoresOrdenados.stream().sorted(Comparator.comparing(Jugadores::getPosicion).thenComparing(Jugadores::getPartidosJugados)).forEach(System.out::println);
        //3.-Filtrar jugadores con más de 5 goles.
        System.out.println("=====FILTRAR JUGADORES CON MAS DE 5 GOLES=====");
        jugadoresOrdenados.stream().filter(n->n.getGoles()>5).forEach(System.out::println);
        //4.-Filtrar jugadores de la posición "Delantera" o "Mediocampo".
        System.out.println("=====FILTRAR JUGADORES DE POSICION DELANTERA O MEDIOCAMPO=====");
        jugadoresOrdenados.stream().filter(n->(n.getPosicion().equals("Delantera")||n.getPosicion().equals("Delantero"))||n.getPosicion().equals("Mediocampista")).forEach(System.out::println);
        //5.-Mostrar los jugadores cuyo nombre contenga la letra "a".
        System.out.println("=====JUGADORES CUYO NOMBRE CONTIENE ALMENOS UNA A=====");
        jugadoresOrdenados.stream().filter(n->n.getNombre().toLowerCase().contains("a")).forEach(System.out::println);
    }
}
