import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.concurrent.LinkedTransferQueue;

//Crear un programa que nos permita introducir  10 numeros entrero en un arreglo y al momento de mostrarlos en pantalla
//        desplazar esos numeros una posicion hacia abajo, el primerop estara en la posicion del segundo , el segundo en la del tercero , etc
public class ejercicio16Logica {
    public static void main(String[] args) {
       int[] entero = new int[10];
       int numero =0;
       var entrada = new Scanner(System.in);
        System.out.println("Ingresa los numeros en el arreglo:");
        for (int i=0; i<5;i++){
            System.out.println("Ingresa el valor "+(i+1)+" :");
            entero[i]=Integer.parseInt(entrada.nextLine());
        }
        System.out.println("Ingresa un numero entero:");
        numero=Integer.parseInt(entrada.nextLine());
        int posicion=0;
        int j=0;
        //Obtener el lugar o indice del numero ingresado
        while (entero[j]<numero && j<=4){
            posicion++;
            j++;
        }
        //hacer el corrimiento
        for (int i=4;i>=posicion;i--){
            entero[i+1]=entero[i];
        }
        //poner el valor solicitado en el arreglo de forma manual
        entero[posicion]=numero;

        //imprimir arreglo
        for (int i=0; i<entero.length;i++){
            System.out.print(entero[i]+" ");
        }

    }
}
//Este programa se resuelve de la siguiente forma : inicializas las variables correspondientes al arreglo, el scanner y otra variable para almacenar los valores
//        en el arreglo , luego haces un for de 0 hasta 4 para llenar los primeros 5 espacios  del arreglo , una vez llenados los espacios del arreglo  hay que introducir un numero entero
//el cual se alamacenara en otra variable , una vez ingresado el numero entero ahora toca saber en donde iria posicionado segun los valores que ya contiene el arreglo ,
//para esto usaremos un while , la condicion debe ser =  El valor del arreglo en la posicon 0 debe ser menos al valor del numero ingresado y  j o la variable del contador debe ser  menor o igua a 4 , ya que son los valores que hemos introducido en el arreglo
//es decir introducimos 5 valores en orden ascendente  por lo que lo ideal es ir comparando si el valor ingresado es mayor que el que esta almacenado en la posicion arreglo[j]
//de 0 hasta 4 porque los demas valores son cero , dentro de este ciclo o bucle iremos aumentando la variable de posicion , ña cual nos permitirá saber la posicion del numero ingresado y tambien la de j , que va de 0 hasta 4
//
//ahora toca hacer el corrimiento una vez que tengo el indice , lo que hay que hacer es que en un ciclo for  que vaya desde 4 hasta la posicon del numero , ajumentar la posicion en uno , es getDecir
//        arreglo[i+1]=arreglo[i]--- esto nos dice que el valor del arreglo en la posicion i , se asiganara a la siguiente posicion del arreglo , ees decir
//        si el numero 5 estaba almacenado en la posicion 4 del arreglo , ahora estará en la 5.
//una ves hecho el recorrido asignamos el valor al slot del arreglo al que le pertenece de forma  manual , es decir  arreglo[posicion]= numero;
//esto quiere decir que el arreglo en la posicion obtenida  tomara el valor de numero