import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ArrayList<Cuenta>lista=new ArrayList<>();
        Scanner entrada=new Scanner(System.in);
        var estado=0;
        while (estado!=5){
            System.out.println("""
                    1.-Agregar cuenta de ahorro
                    2.-Agregar cuenta corriente
                    3.-Mostrar todas las cuentas
                    4.-Transferir dinero
                    5.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Formato ingresado incorrecto...");
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR CUENTA DE AHORRO=====");
                        System.out.println("Ingresa el numero de cuenta:");
                        var numeroCuenta=entrada.nextLine();
                        System.out.println("Ingresa el saldo:");
                        var saldo=Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa el nombre del titular:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el saldo minimo:");
                        var saldoMinimo=Double.parseDouble(entrada.nextLine());
                        Cuenta cuentaAhorro=new CuentaAhorro(numeroCuenta,saldo,nombre,saldoMinimo);//se lleva acabo un upcasting implicito
                        var cuentaNueva=GestionCuentas.agregarCuenta(lista,cuentaAhorro);
                        if (cuentaNueva){
                            System.out.println("Cuenta creada exitosamente");
                        }else {
                            System.out.println("No se ha podido crear la cuenta...");
                        }
                    }
                    case 2->{
                        System.out.println("=====AGREGAR CUENTA CORRIENTE=====");
                        System.out.println("Ingresa el numero de cuenta:");
                        var numeroCuenta=entrada.nextLine();
                        System.out.println("Ingresa el saldo:");
                        var saldo=Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa el nombre del titular:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el sobregiro maximo:");
                        double sobregiroMaximo=Double.parseDouble(entrada.nextLine());
                        CuentaCorriente cuentaCorriente=new CuentaCorriente(numeroCuenta,saldo,nombre,sobregiroMaximo);
                        var cuentaNueva=GestionCuentas.agregarCuenta(lista,cuentaCorriente);
                        if (cuentaNueva){
                            System.out.println("Cuenta creada exitosamente...");
                        }else {
                            System.out.println("Cuenta no agregada...");
                        }
                    }
                    case 3->{
                        System.out.println("=====MOSTRAR TODAS LAS CUENTAS=====");
                        GestionCuentas.mostrarTodos(lista);
                    }
                    case 4->{
                        System.out.println("=====TRANSFERIR DINERO=====");
                        System.out.println("Ingresa el numero de origen:");
                        String numeroOrigen=entrada.nextLine();
                        System.out.println("Ingresa el numero destino:");
                        String numeroDestino=entrada.nextLine();
                        System.out.println("Ingresa el monto:");
                        double monto=Double.parseDouble(entrada.nextLine());
                        //buscar cuentas origen y destino
                        Cuenta origen=GestionCuentas.buscarCuentaPorNumero(lista,numeroDestino);
                        Cuenta destino=GestionCuentas.buscarCuentaPorNumero(lista,numeroDestino);
                        //comprobar que las cuentas no sea null o no existan
                        if (origen==null){
                            throw new IllegalArgumentException("La cuenta no existe...");
                        }
                        if (destino==null){
                            throw new IllegalArgumentException("La cuenta no existe...");
                        }
                        //si las cuentas son encontrada , descontar monto de la cuenta origen y transferirlo a
                        //la cuenta destino
                        if (origen instanceof Transferible cuentaTransferible) {

                            // Intentamos la transferencia. Si falla por saldo/sobregiro, el método del hijo
                            // lanzará su propia excepción y saltará directo al catch principal.
                            if (cuentaTransferible.transferir(destino, monto)) {
                                System.out.println("¡Transferencia exitosa!");
                                System.out.println("Nuevo saldo origen (" + origen.getTitular() + "): $" + origen.getSaldo());
                                System.out.println("Nuevo saldo destino (" + destino.getTitular() + "): $" + destino.getSaldo());
                            }

                        } else {
                            throw new IllegalArgumentException("La cuenta de origen no tiene permitido realizar transferencias.");
                        }
                    }
                    case 5->{
                        System.out.println("Salir...");
                    }
                    default -> System.out.println("Opcion ingresada fuera de rango...");
                }

            }catch (NumberFormatException e){
                System.out.println("Formato ingresado incorrecto..."+e.getMessage());
            }catch (IllegalArgumentException e){
                System.out.println("Error de validacion..."+e.getMessage());
            }
        }
    }
}
