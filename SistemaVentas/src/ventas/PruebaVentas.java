package ventas;

import java.util.ArrayList;
import java.util.Scanner;

public class PruebaVentas {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        ArrayList<Producto>inventario = new ArrayList<>();
        ArrayList<Pedido>pedidos=new ArrayList<>();
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar producto al inventario
                    2.-Mostrar Inventario
                    3.-Crear Pedido (Seleccionar productos)
                    4.-Mostrar todos los pedidos
                    5.-Salir""");
            System.out.println("Ingresa la opcion deseada");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR PRODUCTO AL INVENTARIO=====");
                    System.out.println("Ingresa el nombre del producto:");
                    var nombre= entrada.nextLine();
                    System.out.println("Ingresa el precio del producto:");
                    var precio=Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingresa el stock:");
                    var stock=Integer.parseInt(entrada.nextLine());
                    Producto producto=new Producto(nombre,precio,stock);
                    boolean productoAgregado=GestionVentas.agregarProductoInventario(inventario,producto);
                    System.out.println((productoAgregado) ? "Producto agregado correctamente":"Producto no agregado");
                    break;
                }
                case 2->{
                    System.out.println("=====MOSTRAR INVENTARIO=====");
                    GestionVentas.mostrarInventario(inventario);
                    break;
                }
                case 3->{
                    System.out.println("=====CREAR PEDIDO(SELECCIONAR PRODUCTOS)=====");
                    GestionVentas.crearPedido(pedidos,inventario);
                    break;
                }
                case 4->{
                    System.out.println("=====MOSTRAR TODOS LOS PEDIDOS=====");
                    GestionVentas.mostrarPedidos(pedidos);
                    break;
                }
                case 5->{
                    System.out.println("SALIR...");
                    break;
                }
                default->{
                    System.out.println("Valor ingresado fuera de rango");
                    break;
                }
            }
        }while (estado!=5);
    }
}
