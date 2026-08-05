import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        //creando lista de autos
        List<Auto> autos = Arrays.asList(
                new Auto("Amarok", "Volkswagen", 25000.0),
                new Auto("Corolla", "Toyota", 22000.0),
                new Auto("Civic", "Honda", 24000.0),
                new Auto("Mustang", "Ford", 45000.0),
                new Auto("Onix", "Chevrolet", 16000.0),
                new Auto("Model 3", "Tesla", 38000.0),
                new Auto("Kwid", "Renault", 14000.0),
                new Auto("CX-5", "Mazda", 30000.0),
                new Auto("Sportage", "Kia", 28000.0),
                new Auto("Sentra", "Nissan", 21000.0),
                new Auto("A4", "Audi", 42000.0)
        );

        //1.- Ordenar por precio de menor a mayor
        System.out.println("=====ORDENAR POR PRECIO DE MENOR A MAYOR=====");
        List<Auto>ordenPrecio=new ArrayList<Auto>(autos);
        ordenPrecio.sort(Comparator.comparing(Auto::getCosto));
        ordenPrecio.forEach(System.out::println);
        System.out.println();
        System.out.println();
        //2.- Ordenar por marca y luego por precio usando sorted()
        System.out.println("=====Ordenar por marca y luego por precio usando sorted()=====");
        autos.stream()
                .sorted(Comparator.comparing(Auto::getMarca)
                        .thenComparing(Auto::getCosto))
                .forEach(System.out::println);
        System.out.println();
        System.out.println();
        //3.- filtrar autos cuyo prpecio no supere los 23000
        System.out.println("=====filtrar autos cuyo prpecio no supere los 23000=====");
        autos.stream().filter(
                auto -> auto.getCosto()<=23000
        ).forEach(System.out::println);
        System.out.println();
        System.out.println();
        //4.-Autos con marca chevrolet o Volkswagen
        System.out.println("=====Autos con marca chevrolet o Volkswagen=====");
        autos.stream()
                .filter(auto ->auto.getMarca().equals("Chevrolet") || auto.getMarca().equals("Volkswagen"))
                .forEach(System.out::println);
        System.out.println();
        System.out.println();
        //5.-Autos cuyo modelo contiene almenos una "a"
        System.out.println("=====Autos cuyo modelo contiene almenos una \"a\"======");
        autos.stream()
                .filter(auto -> auto.getModelo().toLowerCase().contains("a"))
                .forEach(System.out::println);
    }
}
