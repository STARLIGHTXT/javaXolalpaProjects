import java.util.Scanner;

public class maximoNumeros {
    static int mayorDeTres(int a,int b,int c){
        int maxVal=0;
        if (a>=b && a>=c){
            maxVal=a;
        }else if (b>=a && b>=c){
            maxVal=b;
        }else {
            maxVal=c;
        }
        return maxVal;
    }
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        int num1=0,num2=0,num3=0;
        System.out.println("Ingresa el primer numero:");
        num1=Integer.parseInt(entrada.nextLine());
        System.out.println("Ingresa el segundo numero:");
        num2=Integer.parseInt(entrada.nextLine());
        System.out.println("Ingresa el tercer numero:");
        num3=Integer.parseInt(entrada.nextLine());
        var max=mayorDeTres(num1,num2,num3);
        System.out.println("El mayor numero es "+max);

        }
    }