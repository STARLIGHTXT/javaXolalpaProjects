import java.util.Scanner;

public class gestionFacturas {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        final var PRECIO_POR_KILO=20.0;
        String codigoProducto="";
        double cantidadKilos=0.0;
        double totalKilo=0.0;
        var acumuladorDinero=0.0;
        var contador=0;
        var contadorKilos=0;

        //solo 5 facturas -facturacion total de las 5 facturas-  - cantidad de kilos vendidos de las 5 facturas - - facturas superiores a 1000 pesos -
        for (int i=0;i<5;i++){
            System.out.println("Ingresa el codigo del producto "+(i+1));
            codigoProducto= entrada.nextLine();
            System.out.println("Ingresa la cantidad de kilos comprada:");
            cantidadKilos= Double.parseDouble(entrada.nextLine());
            contadorKilos+=cantidadKilos;
            totalKilo=PRECIO_POR_KILO*cantidadKilos;
            System.out.println("El total a pagar de la factura "+(i+1)+" es :"+totalKilo);
            acumuladorDinero+=totalKilo;
            if (totalKilo>=1000.0){
                contador++;
            }
        }
        System.out.println("La cantidad de facturas superiores a $1000.0 es :"+contador);
        System.out.println("La cantidad total de kilos vendidos es:"+contadorKilos);
        System.out.println("EL dinero acumulado por las 5 facturas es :"+acumuladorDinero);
    }
}
