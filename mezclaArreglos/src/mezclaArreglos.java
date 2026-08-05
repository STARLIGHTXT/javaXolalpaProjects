import java.util.Scanner;

public class mezclaArreglos {
    public static void main(String[] args) {
        int[] A=new int[12];
        int[] B=new int[12];
        int[] C=new int[24];
        var cont=0;
        var entrada=new Scanner(System.in);
        System.out.println("Ingresa los valores para el arreglo A:");
        for (int i=0;i<A.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            A[i]=Integer.parseInt(entrada.nextLine());
        }
        System.out.println("Ingresa los valores para el arreglo B:");
        for (int i=0;i<B.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            B[i]=Integer.parseInt(entrada.nextLine());
        }
        while (cont<12){
            for (int i=0;i<3;i++){
                C[i]=A[i];
                cont++;
            }

            for (int i=0;i<3;i++){
                C[i]=B[i];
                cont++;
            }
        }
    }
}
