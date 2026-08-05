import java.util.Scanner;

public class Arreglos {
    public static void main(String[] args) {
    //sintaxis simplificada
        int[] enteros={100,200,300,400,500};
        var entrada=new Scanner(System.in);
        System.out.println("Ingresa el largo del arreglo que desees:");
        var largoArreglo=Integer.parseInt(entrada.nextLine());
        for (int i=0;i<enteros.length;i++){
            System.out.println("Ingresa el valor de la posicion "+i+" del arreglo:");
            enteros[i]=Integer.parseInt(entrada.nextLine());
        }
        System.out.println("Los valores ingresados del arreglo son: ");
        for (int i=0;i<enteros.length;i++){
            System.out.println("Posicion: "+i+" valor: "+enteros[i]);
        }

    }
}
