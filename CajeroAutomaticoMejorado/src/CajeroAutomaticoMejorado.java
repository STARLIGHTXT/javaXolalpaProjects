import java.util.Locale;
import java.util.Scanner;

public class CajeroAutomaticoMejorado {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
     String[] nombreUsuario={"Carlos Xolalpa","Daniela Torres","Juan Torres"};
     String[] numeroCuenta={"5619376487","1111333322","555564454"};
     String[] pinUsuario={"1120","1325","2678"};
     double[] salarios={1500.00,1800.00,2200.00};
     var nomUsuario="";
     var numCuenta="";
     var pin="";
     var estado=false;
     var a=0;
     var contador=0;

        //validacion de usuario ,cuenta y pin
        //para el nombre del usuario tengo que validar que la cadena ingresada sea igual a la cadena contenida en el arreglo con posicion 0
            do {
                contador++;
                System.out.println("Introduce tu nombre de usuario:");
                nomUsuario=entrada.nextLine();
                System.out.println("Introduce tu numero de cuenta:");
                numCuenta=entrada.nextLine();
                System.out.println("Introduce tu pin:");
                pin=entrada.nextLine();
                if (nomUsuario.equalsIgnoreCase(nombreUsuario[0]) && numCuenta.equalsIgnoreCase(numeroCuenta[0]) && pin.equals(pinUsuario[0])){
                    estado =true;
                } else if (nomUsuario.equalsIgnoreCase(nombreUsuario[1]) && numCuenta.equalsIgnoreCase(numeroCuenta[1]) && pin.equals(pinUsuario[1])) {
                    estado =true;
                } else if (nomUsuario.equalsIgnoreCase(nombreUsuario[2]) && numCuenta.equalsIgnoreCase(numeroCuenta[2]) && pin.equals(pinUsuario[2])) {
                    estado =true;
                }else {
                    System.out.println("Credenciales incorrectas");
                }
                if (contador==3){
                    System.out.println("Exediste el maximo de intentos...");
                    break;
                }
            }while (estado==false);
            if (nomUsuario.equalsIgnoreCase(nombreUsuario[0]) && numCuenta.equalsIgnoreCase(numeroCuenta[0]) && pin.equals(pinUsuario[0])){
                while (estado==true){
                    System.out.println(nombreUsuario[0]);
                    System.out.println("""
                    Bienvenido al menú, eliga la opcion que desee:
                    1.-Depositar:
                    2.-Retirar:
                    3.-Consultar saldo:
                    4.-Salir:""");
                    a=Integer.parseInt(entrada.nextLine());
                    switch (a){
                        case 1 ->{
                            System.out.println("Deposite la cantidad deseada:");
                        }
                        case 2 ->{
                            System.out.println("Ingrese el monto a retirar:");
                        }
                        case 3->{
                            System.out.println("Aquí puede consultar su saldo:");
                        }
                        case 4->{
                            System.out.println("Hasta luego...");
                        }
                        default -> System.out.println("Ingrese un valor dentro del rango...");
                    }
                }
            }

        if (nomUsuario.equalsIgnoreCase(nombreUsuario[1]) && numCuenta.equalsIgnoreCase(numeroCuenta[1]) && pin.equals(pinUsuario[1])){
            while (estado==true){
                System.out.println(nombreUsuario[1]);
                System.out.println("""
                    Bienvenido al menú, eliga la opcion que desee:
                    1.-Depositar:
                    2.-Retirar:
                    3.-Consultar saldo:
                    4.-Salir:""");
                a=Integer.parseInt(entrada.nextLine());
                switch (a){
                    case 1 ->{
                        System.out.println("Deposite la cantidad deseada:");
                    }
                    case 2 ->{
                        System.out.println("Ingrese el monto a retirar:");
                    }
                    case 3->{
                        System.out.println("Aquí puede consultar su saldo:");
                    }
                    case 4->{
                        System.out.println("Hasta luego...");
                    }
                    default -> System.out.println("Ingrese un valor dentro del rango...");
                }
            }
        }

        if (nomUsuario.equalsIgnoreCase(nombreUsuario[2]) && numCuenta.equalsIgnoreCase(numeroCuenta[2]) && pin.equals(pinUsuario[2])){
            while (estado==true){
                System.out.println(nombreUsuario[2]);
                System.out.println("""
                    Bienvenido al menú, eliga la opcion que desee:
                    1.-Depositar:
                    2.-Retirar:
                    3.-Consultar saldo:
                    4.-Salir:""");
                a=Integer.parseInt(entrada.nextLine());
                switch (a){
                    case 1 ->{
                        System.out.println("Deposite la cantidad deseada:");
                    }
                    case 2 ->{
                        System.out.println("Ingrese el monto a retirar:");
                    }
                    case 3->{
                        System.out.println("Aquí puede consultar su saldo:");
                    }
                    case 4->{
                        System.out.println("Hasta luego...");
                    }
                    default -> System.out.println("Ingrese un valor dentro del rango...");
                }
            }
        }

    }
}



