import java.util.Scanner;

public class examen {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        int[] numEnteros=new int[5];
        var suma=0;
        var prom=0.0;
        var masNum=Integer.MIN_VALUE;
        var minNum=Integer.MAX_VALUE;

            System.out.println("Ingresa 5 numros entros:");
            for (int i=0;i<numEnteros.length;i++){
                System.out.println("Ingresa el numero "+(i+1)+" :");
                numEnteros[i]=Integer.parseInt(entrada.nextLine());
                suma+=numEnteros[i];
            }
            //mayor valor
            for (int i=0;i<numEnteros.length;i++){
                if (numEnteros[i]>masNum){
                    masNum=numEnteros[i];
                }
                if (numEnteros[i]<minNum){
                    minNum=numEnteros[i];
                }
            }
        //calcula promedio
        prom=(double)suma/5;
        System.out.println("promedios = " + prom);
        //El maximo numero es
        System.out.println("El num ero maximo del arreglo es :"+masNum);
        //el minimo numero es
        System.out.println("minNum = " + minNum);
    }
}
