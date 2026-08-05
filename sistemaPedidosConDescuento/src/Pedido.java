import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final int idPedido;
    private static int incremento;
    private List<Producto>productos;
    private double total;
    //constructor
    public Pedido(){
        this.idPedido=++incremento;//incrementa el id cada que el constructor es llamado
        productos=new ArrayList<>();
        this.total=0.0;
    }

    public int getIdPedido() {///solo se puede obtener el id , no modificarlo
        return idPedido;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {//total sin validacion
        this.total = total;
    }
    //metodos
    public boolean agregarProducto(Producto p,int cantidad){
       if (cantidad>0 && p.getStock()>=cantidad){
           p.setStock(p.getStock()-cantidad);
           //añadiendo productos a lista de pedidos
           for (int i=0;i<cantidad;i++){
               productos.add(p);
           }
           return true;
       }
       return false;
    }
    public double calcularTotal(){
        //recorrer la lista deproductos y obtener precio unitario para sumarlo al total
        total=0.0;
        for (Producto prod:productos){
            total+=prod.getPrecio();
        }
        return getTotal();
    }
}
