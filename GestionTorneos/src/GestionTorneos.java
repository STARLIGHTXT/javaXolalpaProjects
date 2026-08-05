import java.util.Scanner;

public class GestionTorneos {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        var cantidadProductos=0;
        var sumaPrecios=0.0;
        var promPrecio=0.0;
        var maxPrecio=0.0;
        var minPrecio=0.0;
        var indiceMax=0;
        var indiceMin=0;
        var nombreProd="";
        var estado=false;
        var estadoBusqueda=false;
        System.out.println("===REGISTRO DE VENTAS===");
       do {
           System.out.println("¿Cuántos productos vendió:?");
           cantidadProductos=Integer.parseInt(entrada.nextLine());
        String[] nombreproductos=new String[cantidadProductos];
        double[] precioProductos= new double[cantidadProductos];
           for (int i=0;i<cantidadProductos;i++){
               System.out.println("Ingresa el nombre del producto "+(i+1));
               nombreproductos[i]=entrada.nextLine();
               System.out.println("Ingresa el precio del producto "+(i+1));
               precioProductos[i]=Double.parseDouble(entrada.nextLine());
               sumaPrecios+=precioProductos[i];
               if (precioProductos[i]>maxPrecio){
                   maxPrecio=precioProductos[i];
                    indiceMax=i;
               }else {
                   minPrecio=precioProductos[i];
                    indiceMin=i;
               }
           }
           System.out.println("===Estadisticas===");
           promPrecio=sumaPrecios/cantidadProductos;
           System.out.printf("El precio promedio de los productos es %.2f",promPrecio);
           System.out.println();
           System.out.println("El precio maximo es:"+maxPrecio+" del producto:"+nombreproductos[indiceMax]);
           System.out.println("El precio minimo es:"+minPrecio+" del producto:"+nombreproductos[indiceMin]);

           System.out.println("===LISTA COMPLETA===");
           for (int i=0;i<cantidadProductos;i++){
               System.out.println((i+1)+".-"+nombreproductos[i]+"--"+precioProductos[i]);
           }

           System.out.println("===BUSQUEDA===");
           do {
               System.out.println("Ingrese el nombre del producto o salir:");
               nombreProd= entrada.nextLine();
               if (nombreProd.equalsIgnoreCase("salir")){
                   estadoBusqueda=true;
               }
               for(int i=0;i<cantidadProductos;i++){
                   if (nombreProd.equalsIgnoreCase(nombreproductos[i])){
                       estado=true;
                   }
               }
               if (estado==true){
                   System.out.println("Producto encontrado...");
               }else {
                   System.out.println("Producto no encontrado...");
               }
           }while (estadoBusqueda==false);
       }while (cantidadProductos>2 || cantidadProductos<10);
    }
}
