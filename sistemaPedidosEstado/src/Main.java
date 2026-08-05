import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("======Lista de pedidos======");
        List<Pedidos>listaPedidosDesdeFuncion=new ArrayList<>(listaPedidos());
        for (Pedidos l:listaPedidosDesdeFuncion){
            System.out.println("No."+l.getNoPedido()+" - Nombre: "+l.getNombre());
        }
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el id del pedido:");
        int id=Integer.parseInt(entrada.nextLine());
        Optional<Pedidos>busquedaPedido=buscarPedido(id);
        if (busquedaPedido.isPresent()){
            Pedidos p=busquedaPedido.get();
            System.out.println("Pedido encontrado: "+p.getNombre());
            Optional<String>fechaEntrega=obtenerFechaEntrega(p);
            if (fechaEntrega.isPresent()){
                System.out.println("La fecha de entrega es : "+fechaEntrega.get());
            }else {
                System.out.println("Pedido pendiente de entrega");
            }
        }else {
            System.out.println("Pedido no encontrado");
        }
    }
    //metodo que devuelve la fecha de entrega
    private static Optional<String> obtenerFechaEntrega(Pedidos p){
        return Optional.ofNullable(p.getFechaEntrega());//no se usar el Optional.empty() pero se que va aquí
    }
    //metodo buscarPedido por id
    private static Optional<Pedidos>buscarPedido(int id){
        return listaPedidos().stream().filter(n->n.getNoPedido()==id).findFirst();
    }
    //simulacion de la base de datosa
    private static List<Pedidos> listaPedidos(){
        List<Pedidos>pedidos=Arrays.asList(
                new Pedidos("Laptop Dell", "2026-03-01", "2026-03-05"),
                new Pedidos("Smartphone Samsung", "2026-03-02", null),            // Entrega pendiente
                new Pedidos("Teclado Mecánico", "2026-03-02", "2026-03-04"),
                new Pedidos("MonitorLG 27", "2026-03-03", null),                 // Entrega pendiente
                new Pedidos("Mouse Logi", "2026-03-03", "2026-03-06"),
                new Pedidos("Audífonos Sony", "2026-03-04", "2026-03-07"),
                new Pedidos("Silla Gamer", "2026-03-05", null),                  // Entrega pendiente
                new Pedidos("Impresora HP", "2026-03-05", "2026-03-09"),
                new Pedidos("Tablet iPad", "2026-03-06", null),                  // Entrega pendiente
                new Pedidos("Disco SSD 1TB", "2026-03-06", "2026-03-08"),
                new Pedidos("Micrófono USB", "2026-03-07", "2026-03-10"),
                new Pedidos("Webcam HD", "2026-03-08", null),                    // Entrega pendiente
                new Pedidos("Router Asus", "2026-03-08", "2026-03-11"),
                new Pedidos("Gabinete PC", "2026-03-09", null),                  // Entrega pendiente
                new Pedidos("Memoria RAM 16GB", "2026-03-10", "2026-03-12")
        );
        return pedidos;
    }
}
