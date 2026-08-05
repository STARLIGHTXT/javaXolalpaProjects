import java.util.Scanner;

public class pideNumeros {
    public static void main(String[] args) {
        //pedir numeros enteros
        //cuando un cero sea introducido, finalizará lña captura de datos
        //sumar los numeros y mostrar la suma en pantalla
        var entrada = new Scanner(System.in);
        var numeroEntero=0;
        var suma=0;
        do {
            System.out.println("Ingresa un numero entero:");
            numeroEntero=Integer.parseInt(entrada.nextLine());
            suma+=numeroEntero;
        }while (numeroEntero!=0);
        System.out.println("La suma total de los numeros ingresados es:"+suma);
    }
}
