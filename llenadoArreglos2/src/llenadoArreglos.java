import java.util.Scanner;

public class llenadoArreglos {
    public static void main(String[] args) {
        var entrada =new Scanner(System.in);
        int[] A=new int[6];
        int[] B=new int[6];
        int[] C=new int[12];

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
        var con=0;
        var m=0;
        while (con<4){ // 1.- m=0  2.-m=1
            for (int i=0;i<3;i++){
                C[m]=A[con+i]; //1.-m=0 ,i=0,con=0 C[0]=A[0+0]   2.-m=1 A=[0+1],I=1 C[1]=A[0+1] 3.- m=2 i=2 C[2]=A[0+2] valor final de m=3 y se rompe el ciclo
                m++;//m=1

            }
            for (int i=0;i<3;i++){
                C[m]=B[con+i]; //1.- m=3 con=0 i=0  C[3]=B[0+0]--C[3]=B[0]--  2.- m=4 con=0 i=1 C[4]=B[0+1] --C[4]=B[1]-- 3.-m=5 i=2 C[5]=B[0+2]--C[5]=B[2]-- valor final de m=6 y se rompe el ciclo
                m++;
            }
            con+=3;// si no pongo esto , "con" avanzará a 1 , el siguiente uso de "con" es el primer for , así que el indice se actualizará mal dando como dato C[m]=A[1+i] = C[6]=A[1+0] por lo que se llenará C  en el espacio 6 con el valor de A[1], lo cual es incorrecto , porque necesitamos los siguientes 3 valores osea A[3]
        }
        for (int i=0;i<C.length;i++){
            System.out.println(C[i]);
        }
    }
}
