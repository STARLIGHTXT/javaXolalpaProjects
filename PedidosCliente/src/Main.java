import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Pedido>listaPedido=new ArrayList<>(listaPedidos());
        //1.-Filtrar pedidos con total mayor a 100
        System.out.println("=====PEDIDO CON TOTAL MAYOR A 100=====");
        listaPedido.stream().filter(p->p.getTotalPedido()>100).forEach(System.out::println);
        //2.-Obtener una lista con los nombres  de los clientes en mayuscula
        System.out.println("=====LISTA CON NOMBRES EN MAYUSCULA=====");
        listaPedido.stream().map(n->n.getNombreCliente().toUpperCase())
                .forEach(System.out::println);
        //3.-Ordenar pedidos por total de mayor a menor e imprimir
        System.out.println("=====ORDENAR PEDIDOS POR TOTAL=====");
        listaPedido.stream().sorted(Comparator.comparing(Pedido::getTotalPedido).reversed())
                .forEach(System.out::println);
        //4.-Mostrar pedido  con el total mas bajo
        System.out.println("=====PEDIDO CON TOTAL MAS BAJO=====");
        listaPedido.stream().min(Comparator.comparing(Pedido::getTotalPedido))
                .ifPresent(p->System.out.println("Nombre:"+p.getNombreCliente()+" Total:"+p.getTotalPedido()));
        System.out.println("=====BUSCAR PEDIDO=====");
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingresa el id del pedido:");
        int id=Integer.parseInt(entrada.nextLine());
        Optional<Pedido>nuevoPedido=buscarPedidoPorId(listaPedido,id);
        if (nuevoPedido.isPresent()){
            Pedido p=nuevoPedido.get();
            System.out.println("Pedido encontrado: "+p.getIdPedido());
        }else {
            System.out.println("Pedido no encontrado");
        }

    }

    private static Optional<Pedido> buscarPedidoPorId(List<Pedido>lista,int id) {
        return
        lista.stream().filter(n->n.getIdPedido()==id).findFirst();
    }

    private static List<Pedido>listaPedidos(){
        List<Pedido>listaped= Arrays.asList(
                new Pedido(101, "Ana", 150.0),
                new Pedido(102, "Luis", 200.0),
                new Pedido(103, "Carlos", 75.0),
                new Pedido(104, "Marta", 120.0),
                new Pedido(105, "Pedro", 300.0)
        );
        return listaped;
    }
}
