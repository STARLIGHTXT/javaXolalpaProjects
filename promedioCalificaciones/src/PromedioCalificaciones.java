import java.util.Scanner;

public class PromedioCalificaciones {
    public static void main(String[] args) {
        //pedir al usuario las calificaciones que desea agregar, pedir las calificaciones, luego calcular el promedio de esas calificaciones
        var entrada = new Scanner(System.in);
        int suma=0;
        System.out.println("Ingresa el numero de calificaciones a ingresar:");
        var numeroCalificaciones=Integer.parseInt(entrada.nextLine());
        int[] arreglo=new int[numeroCalificaciones];

        //pedir calificaciones
        for (int i=0;i<arreglo.length;i++){
            System.out.println("Calificacion ["+i+"]:");
            arreglo [i] =Integer.parseInt(entrada.nextLine());
             suma+=arreglo[i];
        }
        var prom=suma/arreglo.length;
        System.out.println("prom = " + prom);
    }
}
