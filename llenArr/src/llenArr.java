import java.util.Scanner;

public class llenArr {
    public static void main(String[] args) {
        int[] A={100,200,300,400,500,600,700,800,900,1000};
        //Imprime arreglo normal
        for (int i=0;i<A.length;i++){
            System.out.println(A[i]);
        }
        var ultValor=A[9];
        //Empujar un valor hacia la derecha
        for (int i=A.length-1;i>0;i--){
            A[i]=A[i-1];
        }
        A[0]=ultValor;
        //Imprime  el arreglo recorrdo
        for (int i=0;i<A.length;i++){
            System.out.println(A[i]);
        }
    }
}