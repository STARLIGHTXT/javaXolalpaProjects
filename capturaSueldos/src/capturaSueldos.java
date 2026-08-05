import java.util.Scanner;

public class capturaSueldos {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var numeroSueldos=0;
        var maxSueldo=0.0;
        System.out.println("Introduce la cantidad de sueldos:");
        numeroSueldos=Integer.parseInt(entrada.nextLine());
        //declaracion de arreglo para los sueldos
        double[] sueldos =new double[numeroSueldos];
        for (int i=0;i<sueldos.length;i++){
            System.out.println("Introduce el sueldo n°"+(i+1));
            sueldos[i]=Double.parseDouble(entrada.nextLine());
            if (sueldos[i]>maxSueldo){
                maxSueldo=sueldos[i];
            }
        }
        System.out.println("El sueldo maximo ingresado es de: $"+maxSueldo);
    }
}
