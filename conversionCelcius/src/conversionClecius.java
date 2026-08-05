import java.util.Scanner;

public class conversionClecius {
    static double conversion(double numero){
        double faren=numero*((double) 9/5)+32;
        return faren;
    }
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var grados=0.0;
        System.out.println("Ingresa una temperatura en grados C°:");
        grados=Double.parseDouble(entrada.nextLine());
        System.out.println("La conversion de "+grados+" C° a Farenheit es :"+conversion(grados));
    }
}
