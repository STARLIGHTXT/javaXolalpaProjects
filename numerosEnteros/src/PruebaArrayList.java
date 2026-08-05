import java.util.ArrayList;
import java.util.Scanner;

public class PruebaArrayList {
    public static void main(String[] args) {
        int suma=0;
        ArrayList<Integer> entero=new ArrayList<>();
        for (int i=1;i<=20;i++){
            if (i%2==0){
                entero.add(i);
                suma+= i;
            }
        }
        for (int numEntero:entero){
            System.out.print(numEntero+" ");
        }
        System.out.println();
        System.out.println("Suma: "+suma);
    }
}
