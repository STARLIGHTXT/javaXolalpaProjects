import java.util.Scanner;

public class AplicacionCajeroAutomatico {
    public static void main(String[] args) {
        //funciones depositar , retirar y consultar saldo , poner un saldo inicial de 1000 pesos
        final var  saldoInicial=1000;
        double saldoTotal=saldoInicial;
        var entrada= new Scanner(System.in);
        int numOperacion;

        do {
            System.out.println("""
                    Presiona 1 para depositar:
                    Presiona 2 para retirar:
                    prersiona 3 para consultar saldo:
                    presiona 4 para salir:""");
            numOperacion=entrada.nextInt();
            switch (numOperacion){
                case 1:
                    System.out.println("Aquí puedes depositar dinero");
                    System.out.println("Ingresa tu deposito:");
                    var deposito=entrada.nextDouble();
                     saldoTotal+=deposito;
                    System.out.println("Deposito exitoso...");
                    System.out.println("saldoTotal = " + saldoTotal);
                    break;
                case 2:
                    System.out.println("Aquí puedes retirar dinero:");
                    var retiro= entrada.nextDouble();
                   if (retiro < saldoTotal){
                       saldoTotal-=retiro;
                       System.out.println("Retiro exitoso...");
                   }else {
                       System.out.println("Ingresa un valor valido");
                   }

                    break;
                case 3:
                    System.out.println("Aquí puedes consultar tu saldo:");
                    System.out.println("Tu saldo es de "+saldoTotal);
                    break;
                case 4:
                    System.out.println("Vuelva pronto...");
                    break;
                default:
                    System.out.println("Ingrese un valor dentro del rango ");
                    break;
            }

        }while (numOperacion!=4);
    }
}
