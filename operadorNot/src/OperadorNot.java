import java.util.Scanner;

public class OperadorNot {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        var estado=false;
        int a;
        do {
            System.out.println("Bienvenido a Santander , elija la operacion que desee realizar:");
            System.out.println("1.-Retiro de efectivo");
            //a=entrada.nextInt();
            System.out.println("2.-Consulta su saldo");
            //a=entrada.nextInt();
            System.out.println("3.-Donaciones");
            //a=entrada.nextInt();
            System.out.println("4.-Salir");
            a=entrada.nextInt();
//            estado=entrada.nextBoolean();
            switch(a){
                case 1:
                    System.out.println("Ingrese la cantidad que desee retirar:");
                    break;
                case 2:
                    System.out.println("Usted tiene un saldo de 1,000,000$");
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad que desee donar:");
                    break;
                case 4:
                    System.out.println("Si desea salir indique el estado:");
                    estado=entrada.nextBoolean();
                    if (estado==false){
                        System.out.println("Indique otra operacion para continuar");
                    }else {
                        System.out.println("Hasta luego");
                    }
            }

        }while (estado==false);
    }
}
