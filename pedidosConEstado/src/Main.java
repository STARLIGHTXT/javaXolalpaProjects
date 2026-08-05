import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Pedido>lista=new ArrayList<>(listaPedidos());
        System.out.println("=====VISUALIZAR PEDIDOS=====");
        for (Pedido p:lista){
            System.out.println("ID: "+p.getIdpedido()+" Nombre: "+p.getNombre());
        }
        System.out.println("=====FILTRAR PEDIDOS CON TOTAL>100 Y ESTADO ENTREGADO O PENDIENTE");
        lista.stream().filter(p->p.getEntregado().equalsIgnoreCase("Entregado")||p.getEntregado().equalsIgnoreCase("Pendiente"))
                .filter(p->p.getTotal()>100).forEach(System.out::println);
        System.out.println("=====OBTENER NOMBRE DE CLIENTES CON PEDIDO PENDIENTE=====");
        lista.stream().filter(p->p.getEntregado().equalsIgnoreCase("Pendiente")).map(Pedido::getNombre).forEach(System.out::println);
        System.out.println("=====ORDENAR PEDIDOS POR TOTAL DE MAYOR A MENOR  Y LUEGO POR FECHA=====");
        lista.stream().sorted(Comparator.comparing(Pedido::getTotal).reversed().thenComparing(Pedido::getFecha)).forEach(System.out::println);
        System.out.println("=====OBTENER TOTAL DE TODOS LOS PEDIDOS ENTREGADOS=====");
        System.out.println("Total pedidos:"+lista.stream().filter(p->p.getEntregado().equalsIgnoreCase("Entregado")).mapToDouble(Pedido::getTotal).sum());
        System.out.println("=====BUSCAR PEDIDO POR ID=====");
        Scanner entrada= new Scanner(System.in);
        var id=Integer.parseInt(entrada.nextLine());
        Optional<Pedido>busquedaPedido=buscarPedidoPorId(lista,id);
        if (busquedaPedido.isPresent()){
            Pedido p=busquedaPedido.get();
            System.out.println("Nombre:"+p.getNombre()+" Total:"+ p.getTotal()+" Estado:"+p.getEntregado());
        }else {
            System.out.println("Pedido no encontrado");
        }
    }

    private static Optional<Pedido> buscarPedidoPorId(List<Pedido> lista, int id) {
        return  lista.stream().filter(l->l.getIdpedido()==id).findFirst();
    }

    private static List<Pedido>listaPedidos(){
        List<Pedido>lista= Arrays.asList(
                new Pedido("Juan",150.5,"Entregado","2026-03-11"),
                new Pedido("María", 320.0, "Pendiente", "2026-03-12"),
                new Pedido("Carlos", 85.75, "Entregado", "2026-03-10"),
                new Pedido("Ana", 450.0, "Cancelado", "2026-03-14"),
                new Pedido("Luis", 210.30, "Entregado", "2026-03-15"),
                new Pedido("Sofia", 95.0, "En camino", "2026-03-15"),
                new Pedido("Pedro", 540.80, "Pendiente", "2026-03-13"),
                new Pedido("Elena", 125.0, "Entregado", "2026-03-09"),
                new Pedido("Diego", 300.0, "Cancelado", "2026-03-11"),
                new Pedido("Laura", 670.25, "En camino", "2026-03-16")
        );
        return lista;
    }
}
