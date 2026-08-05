import java.util.Scanner;

public class Ciclos {
    public static void main(String[] args) {
//        //Crear la aplicacion de cajero automatico
//        Las funciones principales son depositar, retirar y consultar el saldo , el saldo puede tener un valor inicial , por ejemplo 1000$
//            si haces un retiro se resta de tu saldo y si haces un deposito  se suma a tu saldo
//        Menu:
//        1.-Consulta Saldo
//        2.-Retirar
//        3.-Depositar
//        4.-Salir
//        Escoge una opcion:

        var entrada=new Scanner(System.in);
        var numero=0;
        var saldoInicial=1000.0;
        do {
            System.out.println("""
                     1.-Consulta Saldo
                     2.-Retirar
                     3.-Depositar
                     4.-Salir
                     Escoge una opcion:""");
            numero=entrada.nextInt();
            switch (numero){
                case 1->{
                    System.out.println("Consulta saldo:");
                    System.out.printf("Tu saldo es de %.2f%n",saldoInicial);}
                case 2->{
                    System.out.println("Retirar dinero:");
                    System.out.println("Ingresa la cantidad que desees retirar:");
                    var retiro=entrada.nextFloat();
                    if (retiro>0 && retiro<=saldoInicial){
                        System.out.printf("Su retiro es de: %.2f%n",retiro);
                        saldoInicial-=retiro;
                    }else {
                        System.out.printf("Saldo insuficioente: %.2f%n",saldoInicial);
                    }
                }
                case 3->{
                    System.out.println("Depositar dinero:");
                    System.out.println("Ingrese el monto a depositar:");
                    var monto=entrada.nextFloat();
                    if (monto>0){
                        saldoInicial+=monto;
                    }else{
                        System.out.println("Ingrese una cantidad valida");
                    }
                }
                case 4->{
                    System.out.println("Saliendo del sistema...");
                }
                default -> System.out.println("Ingrese un valor valido");
            }
        }while(numero!=4);
    }
}
