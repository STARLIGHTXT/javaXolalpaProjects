import java.util.Scanner;

public class Ejercicio10arreglos {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        int tamanio;
        var sum=0;
        double prom=0;
        System.out.println("Ingrese el tamaño del arreglo:");
        tamanio=Integer.parseInt(entrada.nextLine());
        //Definicion del arreglo
        double[] arreglo= new double[tamanio];
        for (int tam=0;tam<arreglo.length;tam++){
            System.out.println("Valor ["+tam+"]=");
            arreglo[tam]=Double.parseDouble(entrada.nextLine());
            sum+=arreglo[tam];
            prom=sum/arreglo.length;
        }

        for (int tam=0;tam<arreglo.length;tam++){
            System.out.println("Valor ["+tam+"]="+arreglo[tam]);

        }
        System.out.println("prom = " + prom);
    }
}
