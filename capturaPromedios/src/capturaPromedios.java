import java.util.Scanner;

public class capturaPromedios {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        int[] numeros=new int[10];
        var negativos=0;
        var promPos=0.0;
        var cantPosit=0;
        var cantNegat=0;
        var promNeg=0.0;
        var positivos=0;
        var ceros=0;

        for (int i=0;i<numeros.length;i++){
            System.out.println("Ingresa el numero "+(i+1));
            numeros[i]=Integer.parseInt(entrada.nextLine());
            if (numeros[i]>0){
                positivos+=numeros[i];
                cantPosit++;

            } else if (numeros[i]<0) {
                negativos+=numeros[i];
                cantNegat++;
            }else {
                ceros++;
            }
        }

            //promedio positivos
            promPos= (double) positivos /cantPosit;
            System.out.println("Promedio de numeros positivos: "+promPos);
            //primedio negativos
            promNeg=(double) negativos/cantNegat;
            System.out.println("Promedio de numeros negativos: "+promNeg);
            //numero de ceros
            System.out.println("ceros = " + ceros);

    }
}
