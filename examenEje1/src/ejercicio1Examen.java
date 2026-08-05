import java.util.Scanner;

public class ejercicio1Examen {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Ingresa un numero:");
        var num=entrada.nextInt();
        System.out.println((num>0)? "El numero es positivo" : (num<0)?"El numero es negativo":"El numero es cero");
    }
}
