import java.util.ArrayList;
import java.util.Scanner;

public class PruebaProducto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var estado =0;
        var nombre="";
        var precio=0.0;
        var stock=0;
        Producto produ=new Producto("Nombre",1,1);
        ArrayList<Producto> productos=new ArrayList<>();
        do {
            System.out.println("=====GESTION DE PRODUCTOS=====");
            System.out.println("""
                    1.-Agregar producto
                    2.-Mostrar todos los productos
                    3.-Buscar producto por nombre
                    4.-Eliminar producto por nombre
                    5.-Salir""");
            System.out.println("Ingresa tu seleccion:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR PRODUCTO=====");
                    System.out.println("Ingresa el nombre del producto:");
                    nombre=entrada.nextLine();
                    System.out.println("Ingresa el precio del producto:");
                    precio=Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingresa la cantidad de stock:");
                    stock=Integer.parseInt(entrada.nextLine());
                    produ=new Producto(nombre,precio,stock);
                    if (produ.agregarProducto(productos)) {
                        System.out.println("Producto duplicado , ingrese uno valido");
                    }else {
                        System.out.println("Producto ingresado correctamente");
                    }
                    break;
                }
                case 2->{
                    System.out.println("=====MOSTRAR TODOS LOS PRODUCTOS=====");
                    for (Producto prod:productos){
                        prod.mostrarProductos();
                    }
                    break;
                }
                case 3->{
                    //pude haber evitado el constructor fantasma con un static pero com o aun no veo el conterxto estatico entonces lo dejaré así por ahora
                    System.out.println("======BUSCAR PRODUCTOS POR NOMBRE=====");
                    System.out.println("Ingresa el nombre del producto que desees buscar:");
                    nombre= entrada.nextLine();
                    if (produ.buscarProductoPorNombre(nombre,productos)==null){
                        System.out.println("Producto no encopmtrado");
                    }
                    break;
                }
                case 4->{
                    System.out.println("======ELIMINAR PRODUCTO POR NOMBRE=====");
                    System.out.println("Ingresa el nombre del producto que desees eliminar:");
                    nombre= entrada.nextLine();
                    produ.eliminarProductoPorNombre(nombre,productos);
                    break;
                }
                case 5->{
                    System.out.println("saliendo...");
                    break;
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango");
                }
            }
        }while (estado!=5);
    }
}
