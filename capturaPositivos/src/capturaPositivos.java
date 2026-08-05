import java.util.Scanner;

public class capturaPositivos {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var numPositivo=0;
        var suma=0;
        var prom=0;
        var cont=0;
        do {
            cont++;
            System.out.println("Ingresa un numero positivo:");
            numPositivo=Integer.parseInt(entrada.nextLine());
            suma+=numPositivo;
            prom=suma/cont;
        }while (numPositivo>0);
        System.out.println("prom = " + prom);
    }
}
