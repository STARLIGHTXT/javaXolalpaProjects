import java.util.Scanner;

public class llenadoArreglo {
    static int arreglo(int[] arreglo){
    int suma=0;
    double prom=0.0;
    for (int i=0;i<arreglo.length;i++){
        suma+=arreglo[i];
    }
    //promedio
        prom=suma/arreglo.length;
        System.out.println("promedio = " + prom);
    return suma;

    }

    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var estado=false;
        int[] arr=new int[100];
        for (int i=0;i<100;i++){
            arr[i]=i;
        }
        System.out.println(arreglo(arr));
        System.out.println("Ingresa el valor que deseas encontrar:");
        int valor=Integer.parseInt(entrada.nextLine());
        for (int i=0;i<arr.length;i++){
            if (arr[i]==valor){
                estado =true;
            }
        }
        if(estado==true){
            System.out.println("El numero que buscas ha sido encontrado");
        }else {
            System.out.println("Numero no encontrado");
        }
    }
}
