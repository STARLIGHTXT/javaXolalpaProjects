import java.util.Scanner;

public class llenadoArreglos {
    public static void main(String[] args) {
        int[] arregloA=new int[10];
        int[] arregloB=new int[10];
        int[] arregloC=new int[20];
        var entrada=new Scanner(System.in);
        System.out.println("Ingresa los valores del arreglo A:");
        for (int i=0;i<arregloA.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            arregloA[i]=Integer.parseInt(entrada.nextLine());
        }
        System.out.println("Ingresa los valores del arreglo B:");
        for (int i=0;i<arregloA.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            arregloB[i]=Integer.parseInt(entrada.nextLine());
        }
        //llenado del 3er arrewglo
        for (int i=0;i<=9;i++){
            arregloC[i]=arregloA[i];
            arregloC[i+10]=arregloB[i];
            //System.out.println("arregloC = " + arregloC[i]);
        }

        for (int j=0;j<arregloC.length;j++){
            System.out.println("arregloC = " + arregloC[j]);
            System.out.println("arregloC = " + arregloC[j+10]);
        }
    }
}
