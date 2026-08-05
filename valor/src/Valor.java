import java.util.Scanner;

public class Valor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingresa un numero");
        var num=entrada.nextInt();
        if(num>0){
            System.out.println("el numeero "+num+" es positivo");
        }else if (num<0){
            System.out.println("el numeero "+num+" es negativo");
        }else {
            System.out.println("El numero "+num+" es cero");
        }
    }
}
