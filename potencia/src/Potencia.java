import java.util.Scanner;

public class Potencia {
    public static void main(String[] args) {
        //pedir 2 numeros al usuario y calcular su potencia
        Scanner entrada = new Scanner(System.in);
        var num1=0;
        var num2=0;
        var acum=1;
        System.out.println("Ingresa la base:");
        num1=entrada.nextInt();
        System.out.println("Ingresa la potencia:");
        num2=entrada.nextInt();
        for (int i=1;i<=num2;i++){
            acum*=num1;
        }
        System.out.println(acum);
    }
}
