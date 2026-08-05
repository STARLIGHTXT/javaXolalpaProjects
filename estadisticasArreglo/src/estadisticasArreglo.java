import java.util.Scanner;

public class estadisticasArreglo {
    //Definicion de metodos

    // Recibe el arreglo y devuelve la suma de sus elementos
    static int sumar(int[] arreglo){
        int suma=0;
        for (int i=0;i< arreglo.length;i++){
            suma+=arreglo[i];
        }
        System.out.println("Suma de elementos:"+suma);
        return suma;
    }

    // Recibe el arreglo y devuelve el promedio (double)
    static double promedio(int[] arreglo){
        int suma=0;
        int cont=0;
        double prom=0.0;
        for (int i=0;i< arreglo.length;i++){
            suma+=arreglo[i];
            cont++;
        }
        prom=(double)suma/cont;
        System.out.printf("Promedio: %.2f",prom);
        System.out.println();
        return prom;
    }

    // Recibe el arreglo y devuelve el valor máximo
    static int maximo(int[] arr){
        int minVal=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            if (arr[i]>minVal){  //arr=7  minval==-1242423434
                minVal=arr[i];//arr>minval -> arr=minVal minVal=7
            }
        }
        System.out.println("Valor maximo ingresado: "+minVal);
        return minVal;
    }

    // Recibe el arreglo y devuelve el valor mínimo
    static int minimo(int[] arr){
        int maxVal=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++){
            if (arr[i]<maxVal){
                maxVal=arr[i];
            }
        }
        System.out.println("Minimo valor ingresado: "+maxVal);
        return maxVal;
    }

    // Recibe el arreglo y un número, y devuelve true si el número existe en el arreglo
    static boolean contiene(int[] arr, int valor) {
        var estado=false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == valor) {
                estado= true;
                break;
            } else {
                estado= false;
            }
        }
        System.out.println("estado = " + estado);
        return estado;
    }

    // Recibe el arreglo y devuelve un nuevo arreglo con los elementos en orden inverso (sin modificar el original)
    static int[] invertir(int[] arre){
        int[] arreglo=new int[arre.length];//arre=n n=3
        int contador=arreglo.length-1;//n puede tomar valores de 0,1,2, por lo que si no le resto 1 el arreglo se rompe porque estaría contando un tam de 4 (0,1,2,3)
    for (int i=0;i< arreglo.length;i++){
        arreglo[contador]=arre[i];
        contador--;
    }
        System.out.println("Arreglo normal:");
        for (int i=0;i<arre.length;i++) {
            System.out.println(arre[i]);
        }
        System.out.println("Arreglo invertido:");
    for (int i=0;i<arre.length;i++){
        System.out.println(arreglo[i]);
    }
    return arreglo;
    }

//    // Recibe el arreglo y lo muestra en consola con formato [a, b, c, ..., z]
//    static void mostrar(int[] arr){
//
//    }

    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var tamArreglo=0;
        System.out.println("Ingresa el tamaño del arreglo (3-15):");
        do {
            tamArreglo=Integer.parseInt(entrada.nextLine());
            if (tamArreglo<3){
                System.out.println("Valor fuera de rango, intentelo otra vez...");
            }
            if (tamArreglo>15){
                System.out.println("Valor fuera de rango, intentalo otra vez...");
            }
        }while (tamArreglo>15 || tamArreglo<3);
        int[] arr=new int[tamArreglo];

        //llenado del arreglo
        System.out.println("Ingresa los valores del arreglo:");
        for (int i=0;i<arr.length;i++){
            System.out.println("Ingresa el valor "+(i+1));
            arr[i]=Integer.parseInt(entrada.nextLine());
        }
        //llamada de los metodos

        //metodo suma de elementos del arreglo
        sumar(arr);
        //metodo para calcular el promedio de los elementos del arreglo
        promedio(arr);
        //Muestra el valor maximo del arreglo
        maximo(arr);
        //Muestra el valor minimo ingresado
        minimo(arr);
        //Recibe el arreglo y un número, y devuelve true si el número existe en el arreglo
        int val=0;
        System.out.println("Ingresa el valor que desees buscar:");
        val=Integer.parseInt(entrada.nextLine());
        contiene(arr,val);
        //invierte el arreglo original
        invertir(arr);
    }
}
