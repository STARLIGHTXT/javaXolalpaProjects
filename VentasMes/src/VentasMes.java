import java.util.Scanner;

public class VentasMes {
    public static void main(String[] args) {
        //almacenarlas 30 ventas de un mes , cuantas ventas superaron los 2000 pesos y cuales fueron
        var contador=0;

        var entrada=new Scanner(System.in);
        double[] ventasPrecio=new double[30];
        String[] nombreProducto=new String[30];
        for (int i=0;i< ventasPrecio.length;i++){

            System.out.println("Ingresa el nombre del producto "+(i+1)+" :");
            nombreProducto[i]= entrada.nextLine();
            System.out.println("Ingresa el precio del producto "+(i+1)+" :");
            ventasPrecio[i]=Double.parseDouble(entrada.nextLine());
        }
        System.out.println("====RESUMEN Productos mayores a 2000.00$====");
        for (int j=0;j<30;j++){
            if (ventasPrecio[j]>=2000.0){
                System.out.println("Nombre del producto: "+nombreProducto[j]);
                System.out.println("Precio del producto: "+ventasPrecio[j]);
                contador++;
            }
        }
        System.out.println("Numero de productos con precio mayor a 2000.00$ contabilizado: "+contador);

    }
}
