import java.util.Scanner;

public class mayordeunArreglo {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var tamanio=0;
        var maxNum=0;
        var minNum=0;

        System.out.println("Ingresa el tamaño del arreglo:");
        tamanio=Integer.parseInt(entrada.nextLine());
        int[] numeros=new int[tamanio];

        for (int i=0;i<numeros.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" del arreglo:");
            numeros[i]=Integer.parseInt(entrada.nextLine());
            if (numeros[i]>=maxNum){
                maxNum=numeros[i];
            }
            if (numeros[i]<maxNum && numeros[i]<minNum) {
                minNum=numeros[i];
            }
        }
        System.out.println("El numero mayor ingresado es :"+maxNum);
        System.out.println("El numero menor ingresado es : "+minNum);
    }
}
