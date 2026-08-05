import java.util.ArrayList;
import java.util.Scanner;

public class GestionPedidos {
    //AGREGAR PRODUCTO AL INVENTARIO(ELEGIR TIPO)
    public static boolean agregarProducto(ArrayList<Producto> productos, Producto p) {
        if (p == null) {
            return false;
        }
        productos.add(p);
        return true;
    }

    //MOSTRAR INVENTARIO
    public static void mostrarInventario(ArrayList<Producto> productos) {
        for (Producto prod : productos) {
            System.out.println(prod);
        }
    }

    //CREAR PEDIDO
    public static Pedido crearPedido(ArrayList<Producto> productos, Scanner entrada) {
        if (productos == null) {
            throw new NullPointerException("No hay productos disponibles aun...");
        } else {
            //mostrar todos los productos enumerados
            for (int i = 0; i < productos.size(); i++) {
                System.out.println((i + 1) + ".-" + productos.get(i).getNombre() + " | Stock: " + productos.get(i).getStock() + " | Tipo: " + productos.get(i).getTipo());
            }
            ArrayList<Producto> carrito = new ArrayList<>();
            boolean estado = true;
            while (estado) {
                System.out.println("Ingresa el numero del producto para agregarlo o cero para terminar:");
                int numero = Integer.parseInt(entrada.nextLine());
                if (numero == 0) {
                    estado = false;
                } else if (numero < 0 || numero > productos.size()) {
                    System.out.println("Valor fuera de rango , intentalo denuevo...");
                } else {
                    //disminuir en 1 el stock
                    if (productos.get(numero - 1).getStock() > 0) {
                        carrito.add(productos.get(numero - 1));
                        //disminuir el stock en 1
                        productos.get(numero-1).setStock(productos.get(numero-1).getStock()-1);
                    } else {
                        System.out.println("Stock insuficiente...");
                    }
                }
            }
            if (!carrito.isEmpty()){
                return new Pedido(carrito);
            }else {
                return null;
            }
        }
    }
    public static void mostrarPedidos(ArrayList<Pedido>listaPedidos){
        if (listaPedidos==null){
            System.out.println("Aun no hay pedidos");
        }else {
            for (Pedido ped:listaPedidos){
                System.out.println(ped);
            }
        }
    }
}
