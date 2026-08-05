import java.util.Scanner;

public class invertirArreglo {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var tamanio=0;
        System.out.println("Ingresa el tamaño del arreglo:");
        tamanio=Integer.parseInt(entrada.nextLine());
        int[] arreglo=new int[tamanio];
        for (int i=0;i<arreglo.length;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            arreglo[i]=Integer.parseInt(entrada.nextLine());
        }

        for (int j=0;j<arreglo.length;j++){
            System.out.println(arreglo[j]);
            System.out.println(arreglo[9-j]);
        }
    }
}
