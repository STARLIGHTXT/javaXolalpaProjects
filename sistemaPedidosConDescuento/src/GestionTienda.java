import java.util.ArrayList;
import java.util.List;

public class GestionTienda {
    private static List<Producto> inventario=new ArrayList<>();
    public static boolean agregarProducto(Producto p){
        if (buscarProducto(p.getId())!=null){
            throw new IllegalArgumentException("Prodcuto duplicado");
        }
        inventario.add(p);
        return true;
    }
    public static Producto buscarProducto(String id){
        for (Producto prod:inventario){
            if (prod.getId().equalsIgnoreCase(id)){
                return prod;
            }
        }
        return null;
    }
    public static void mostrarInventario(){
        if (inventario.isEmpty()){
            System.out.println("El inventario esta vacio");
            return;
        }
        for (Producto pro:inventario){
            System.out.println(pro);//se llama al toString de cada objeto
        }
    }
    public static void crearPedido(List<Pedido>pedidos){
        Pedido nuevoPedido=new Pedido();
        pedidos.add(nuevoPedido);
    }
    public static void mostrarPedidos(){

    }
}
