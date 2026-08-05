import java.util.Scanner;

public class tablaMultiplicar {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        var num=0;
        var res=0;
        System.out.println("Ingresa un numero para calcular su tabla de multiplicar:");
        num=entrada.nextInt();
        for (int i=1;i<=10;i++){
            res=num*i;
            System.out.println(num+"x"+i+"="+res);
        }
    }
}
