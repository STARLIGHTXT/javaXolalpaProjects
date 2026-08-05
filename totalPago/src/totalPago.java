import java.util.Scanner;

public class totalPago {
    public static void main(String[] args) {
        //cada pieza de pan tiene un precio de 5 pesos
        //si el cliente compra mas de 50 piezas , le costará a 4.50
        //si el cliente compra  mas de 100 piezas , le costará 4 pesos
        //programa que pida capturar la cantidad de piezas que el clñiente compró y el total a pagar

        var entrada=new Scanner(System.in);
        var cantidadPanes=0;
        var precioPan=5.0;
        var total=0.0;
        System.out.println("Ingresa la cantidad de panes que deseas comprar:");
        cantidadPanes= Integer.parseInt(entrada.nextLine());

        if (cantidadPanes>50 && cantidadPanes<100){
            precioPan=4.50;
            total=precioPan*cantidadPanes;
            System.out.println("La cantidad de panes comprada es : "+cantidadPanes+" El costo total es: "+total);
            System.out.println("El costo por unidad es :"+precioPan);
        }else if (cantidadPanes>100){
            precioPan=4.0;
            total=precioPan*cantidadPanes;
            System.out.println("La cantidad de panes comprada es : "+cantidadPanes+" El costo total es: "+total);
            System.out.println("El costo por unidad es :"+precioPan);
        }else if (cantidadPanes<50 && cantidadPanes>0){
            System.out.println("Descuento no aplicado , compre mas pan...");
            total=precioPan*cantidadPanes;
            System.out.println("La cantidad de panes comprada es : "+cantidadPanes+" El costo total es: "+total);
            System.out.println("El costo por unidad es :"+precioPan);
        }
    }
}
