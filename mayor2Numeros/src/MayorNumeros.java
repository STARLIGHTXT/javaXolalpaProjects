import java.sql.SQLOutput;
import java.util.Scanner;

public class MayorNumeros {
    public static void main(String[] args) {
        //identificar el mayor de 2 numeros ingresador por pantalla
        var entrada= new Scanner(System.in);
        var num1=0;
        var num2=0;
        System.out.println("Ingresa el primer numero:");
        num1=entrada.nextInt();
        System.out.println("Ingresa el segundo numero");
        num2=entrada.nextInt();
        if (num1>num2){
            System.out.println("El numero mayor es "+num1);
        } else if (num1<num2) {
            System.out.println("el numero mayor es "+num2);
        }else {
            System.out.println("los numeros "+num1+" y "+num2+" son iguales");
        }
        System.out.println((num1>num2)? "num mayor:"+num1:"num menor:"+num2);
    }
}
