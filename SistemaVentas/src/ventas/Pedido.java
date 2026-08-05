package ventas;

import java.util.ArrayList;

public class Pedido {
    private final int idPedido;
    private ArrayList<Producto>productos;
    private double total;
    private static  int contadorPedidos;
    //Constructor
    public Pedido(){
        this.idPedido=++contadorPedidos;
        this.productos=new ArrayList<>();
        total=0.0;
    }
    //getters y setters
    public int getIdPedido() {
        return idPedido;
    }
    public double getTotal() {
        return total;
    }
    //METODOS
    public void agregarProducto(Producto p){
        productos.add(p);
        this.total+=p.getPrecio();
    }
   public void mostrarPedido(){
       System.out.println("ID Pedido: "+getIdPedido());
        for (Producto prod: productos){
            prod.mostrarInfo();
        }
       System.out.println("Total: "+getTotal());
   }
}
