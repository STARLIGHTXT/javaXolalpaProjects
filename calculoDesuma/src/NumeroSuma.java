import java.util.Scanner;

public class NumeroSuma {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var num=0;
        var contador=0;

            System.out.println("Ingresa un numero positivo");
            num=entrada.nextInt();
            if (num>0){
                for (int i=1;i<=num;i++){
                   if (i%2==0){
                       //System.out.println(i);
                       contador=contador+i;
                   }
                }
                System.out.println("La suma de pares hasta "+num+" es "+contador);
            }else{
                System.out.println("Ingresa un numero positivo...");
            }
    }
}
