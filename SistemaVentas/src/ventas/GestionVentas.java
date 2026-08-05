package ventas;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionVentas {
    static boolean agregarProductoInventario(ArrayList<Producto>inventario,Producto p){
        for (Producto produ: inventario){
            if (produ.getNombre().equalsIgnoreCase(p.getNombre())){
                return false;
            }
        }
        inventario.add(p);
        return true;
    }
    static void mostrarInventario(ArrayList<Producto> inventario){
        if (inventario.isEmpty()){
            System.out.println("Aun no hay productos en el inventaario...");
        }else {
            for (Producto prod: inventario){
                prod.mostrarInfo();
            }
        }
    }
    static Producto buscarProducto(ArrayList<Producto> inventario,String nombre){
        for (Producto prod: inventario){
            if (prod.getNombre().equalsIgnoreCase(nombre)){
                return prod;
            }
        }
        return null;
    }
    static void crearPedido(ArrayList<Pedido> pedido, ArrayList<Producto> inventario){
        Pedido pedido1 = new Pedido(); // Creamos el pedido vacío
        Scanner entrada = new Scanner(System.in);
        String estado;

        do {
            System.out.println("Ingrese el nombre del producto o salir:");
            estado = entrada.nextLine(); // Ingresa el nombre del producto

            if (!estado.equalsIgnoreCase("salir")){
                Producto nuevoProducto = buscarProducto(inventario, estado);

                if (nuevoProducto != null){
                    // u método vender ya verifica el stock y resta 1 de forma segura
                    if (nuevoProducto.vender(1)) {
                        // AQUÍ: Metemos el producto al carrito de este pedido
                        pedido1.agregarProducto(nuevoProducto);
                        System.out.println("El producto: " + nuevoProducto.getNombre() + " ha sido agregado al pedido.");
                    } else {
                        System.out.println("No hay suficiente stock de este producto...");
                    }
                } else {
                    System.out.println("El producto no existe en el inventario.");
                }
            } else {
                System.out.println("Finalizando la carga de productos...");
            }
        } while (!estado.equalsIgnoreCase("salir"));

        // AL FINALIZAR EL CICLO: Guardamos el pedido completo en la lista de la tienda
        if (pedido1.getTotal() > 0) { // Validamos que al menos se haya comprado algo
            pedido.add(pedido1);
            System.out.println("\n--- ¡Pedido creado con éxito! ---");
            pedido1.mostrarPedido(); // Mostramos el ticket de una vez
        } else {
            System.out.println("No se generó ningún pedido porque no agregaste productos.");
        }
    }
    public static void mostrarPedidos(ArrayList<Pedido> pedidos){
        for (Pedido peid: pedidos){
            peid.mostrarPedido();
        }
    }
}
