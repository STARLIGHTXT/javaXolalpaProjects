import java.util.Scanner;

public class SistemaCalificaciones {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        System.out.println("Introduce tu calificacion:");
        var calificacion=entrada.nextInt();
        //System.out.println((calificacion<=10 && calificacion>=0)? "Calificacion ingresada: "+calificacion:"Calificacion fuera de rango");
        if (calificacion<=10 && calificacion>=0){
            switch (calificacion){
                case 10,9 -> System.out.println("calificacion final :A");
                case 8,7 -> System.out.println("calificacion final :B");
                case 6 -> System.out.println("calificacion final :c");
                default -> System.out.println("calificacion final :F");
            }
        }else {
            System.out.println("Ingresa una calificacion dentro del rango");
        }
    }
}
