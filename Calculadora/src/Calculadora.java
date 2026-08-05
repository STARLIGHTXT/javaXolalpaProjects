import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        var num=false;
        int opcion;
        System.out.println("*** Calculadora en Java ***");
        while (num==false){
            System.out.println("""
                    Menú:
                    1.-Sumar:
                    2.-Restar:
                    3.-Multiplicar:
                    4.-Dividir:
                    5.-salir:
                    Elige una opcion:""");
            opcion= Integer.parseInt(entrada.nextLine());
            switch (opcion){
                case 1->{
                    System.out.println("Suma de dos numeros:");
                    System.out.println("Ingrese el primer numero:");
                    var a=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingrese el segundo numero:");
                    var b=Integer.parseInt(entrada.nextLine());
                    var suma= a+b;
                    System.out.println("suma = " + suma);
                }
                case 2->{
                    System.out.println("Resta de dos numeros:");
                    System.out.println("Ingrese el primer numero:");
                    var a=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingrese el segundo numero:");
                    var b=Integer.parseInt(entrada.nextLine());
                    var resta= a-b;
                    System.out.println("resta = " + resta);
                }
                case 3->{
                    System.out.println("Multiplicacion de dos numeros:");
                    System.out.println("Ingrese el primer numero:");
                    var a=Integer.parseInt(entrada.nextLine());
                    System.out.println("Ingrese el segundo numero:");
                    var b=Integer.parseInt(entrada.nextLine());
                    var multiplicacion= a*b;
                    System.out.println("multiplicacion = " + multiplicacion);
                }
                case 4->{
                    System.out.println("Division de dos numeros:");
                    System.out.println("Ingrese el primer numero:");
                    var a=Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingrese el segundo numero:");
                    var b=Double.parseDouble(entrada.nextLine());
                    var division= a/b;
                    System.out.println("division = " + division);
                }
                case 5->{
                    System.out.println("Hasta pronto...");
                    num=true;
                }
                default -> {
                    System.out.println("Ingrese una opcion valida...");
                }
            }
        }
    }
}
