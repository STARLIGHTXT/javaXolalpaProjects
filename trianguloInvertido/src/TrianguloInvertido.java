import java.util.Scanner;

public class TrianguloInvertido {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Introduce la altura:");
        var altura=entrada.nextInt();
     if (altura<10 && altura >0){
         for (int i=1;i<=altura;i++){
//            System.out.print("*");//filas
             for (int j=altura-i+1;j>=1;j--){
                 System.out.print(j);//filas
             }
             System.out.println();
         }
     }
     else {
         System.out.println("Ingresa un valor valido...");
     }
    }
}
