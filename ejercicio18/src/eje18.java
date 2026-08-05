import java.util.Scanner;

public class eje18 {
    //metodo que devuelva  el total a pagar
//    static double totalPago(int cantidadPiezas ,double[] arregloPiezas){
//        double descuento=0.2;
//        double total=0.0;
//        double totalConDescuento=0.0;
//        double acumulador=0.0;
//        if (cantidadPiezas>=100){
//            for (int i=0; i< arregloPiezas.length;i++){
//                total=arregloPiezas[i]*0.2;
//                totalConDescuento=arregloPiezas[i]-total;
//                arregloPiezas[i]=totalConDescuento;
//                acumulador+=arregloPiezas[i];
//            }
//        }else {
//                acumulador=arregloPiezas[0]*cantidadPiezas;
//        }
//        return acumulador;
//    }
    public static void main(String[] args) {
//        programa que pida la cantidad de piezas compradas  y el precio por pieza
//                si se compran 100 o mas piezas , se dará el 20 de descuento x pieza
//                calcular el total a pagar usando un metodo
//        var entrada = new Scanner(System.in);
//        var cantidadPiezas=0;
//        var precioPorPieza=0.0;
//        double[] preciosPiezas=null;
//        do {
//            System.out.println("Ingresa la canirdad de piezas que desees comprar:");
//            cantidadPiezas=Integer.parseInt(entrada.nextLine());
//            preciosPiezas=new double[cantidadPiezas];
//            if (cantidadPiezas<=0){
//                System.out.println("Ingresa una cantidad correcta...");
//            }
//        }while (cantidadPiezas<1);
//
//        do {
//            System.out.println("Ingresa el precio por pieza::");
//            precioPorPieza=Double.parseDouble(entrada.nextLine());
//            if (precioPorPieza<=0){
//                System.out.println("Ingresa una cantidad correcta...");
//            }
//        }while (precioPorPieza<1);
//        for (int i=0;i<cantidadPiezas;i++){
//            preciosPiezas[i]=precioPorPieza;
//        }
//        //MOSTRAR INFORMACION GENERAL
//        System.out.println("Precio por pieza: "+precioPorPieza);
//        System.out.println("Cantidad comprada: "+cantidadPiezas);
//        System.out.println("El total a pagar es : "+totalPago(cantidadPiezas,preciosPiezas));
//


        //Ahora hay quie hacer lo mismo pero sin el arreglo
        Scanner entrada = new Scanner(System.in);
        int cantidadPiezas=0;
        double precioPorPieza=0.0;

        do {
            System.out.println("Ingresa el numerom de piezas a comprar:");
            cantidadPiezas=Integer.parseInt(entrada.nextLine());
            System.out.println((cantidadPiezas<1)? "Ingresa una cantidad correcta...":" Cantidad dentro del rango...");

        }while (cantidadPiezas<1);
        do {
            System.out.println("Ingresa el precio por pieza:");
            precioPorPieza=Integer.parseInt(entrada.nextLine());
            System.out.println((precioPorPieza<0.0)? "Ingresa una cantidad correcta...":" Cantidad dentro del rango...");

        }while (precioPorPieza<0.0);
        var totalEnMain=totalCompra(cantidadPiezas,precioPorPieza);//evita llamar varias veces la funcion
        if (cantidadPiezas>=100){
            System.out.println("Se te aplicara un descuento del 20% a cada producto!!!!!!");
            System.out.println("=====INFORMACION GENERAL DE LA COMPRA=====");
            System.out.println("Cantidad de piezas compradas: "+cantidadPiezas);
            System.out.println("Precio por pieza: "+precioPorPieza);
            System.out.println("Total con descuento del 20% :"+totalEnMain);
        }else {
            System.out.println("Para aplicar a un descuento compra mas piezas...");
            System.out.println("=====INFORMACION GENERAL DE LA COMPRA=====");
            System.out.println("Cantidad de piezas compradas: "+cantidadPiezas);
            System.out.println("Precio por pieza: "+precioPorPieza);
            System.out.println("Total sin descuento del 20% :"+totalEnMain);
        }

    }
    static double totalCompra(int cantidadPiezas,double precioPorPieza){
        var descuento=0.0;
        var totalConDescuento=0.0;
        var precioTotal=0.0;
        if (cantidadPiezas>=100){
            descuento=precioPorPieza*0.2;
            totalConDescuento=precioPorPieza-descuento;
            precioTotal=totalConDescuento*cantidadPiezas;
        }else {
            precioTotal=cantidadPiezas*precioPorPieza;
        }
        return precioTotal;
    }
}
