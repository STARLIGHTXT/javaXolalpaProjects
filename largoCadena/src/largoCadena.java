import java.util.Random;
import java.util.Scanner;
import java.util.SimpleTimeZone;

public class largoCadena {
    static String generarId(String nombre,String apellido,String anio,String aleatorio){
        String iD="";
        var subcadenaNombre=nombre.substring(0,2);//CARLOS
        var subcadenaApellido=apellido.substring(0,2);//XOLALPA
        var subcadenaNacimiento=anio.substring(1,3);//2000
        var nuevoAleatorio=aleatorio.substring(2,4);
        iD=subcadenaNombre+subcadenaApellido+subcadenaNacimiento+nuevoAleatorio;
        return iD;
    }
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var aleatorio=new Random();
        var numeroAleatorio= aleatorio.nextInt(1000,10000-1);
        String nombre="";
        String primerApellido="";
        String anioNacimiento="";
        System.out.println("Ingresa tu nombre:");
        nombre=entrada.nextLine().toUpperCase();

        System.out.println("Ingresa tu primer apellido:");
        primerApellido=entrada.nextLine().toUpperCase();

        System.out.println("Ingresa tu año de nacimiento(YYYY):");
        anioNacimiento=entrada.nextLine();

        var numeroCadena= Integer.toString(numeroAleatorio);
        //generarId(nombre,primerApellido,anioNacimiento,numeroCadena);
        System.out.println("El ID generado con tus datos es : "+generarId(nombre,primerApellido,anioNacimiento,numeroCadena));
    }
}
