import java.util.ArrayList;

public class Pedido {
    private final int idPedido;
    private ArrayList<Producto>productos;
    private static int contador;
    //CONSTRUCTOR
    public Pedido(ArrayList<Producto>productos){
        setProductos(productos);
        idPedido=++contador;
    }
    public int getIdPedido() {
        return idPedido;
    }
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        if (productos.isEmpty()){
            throw new NullPointerException("No hay pedidos aun");
        }
        this.productos = productos;
    }
    //METODOS E IMPLEMENTACIONES
    public boolean agregarProducto(Producto p){
        if (p!=null){
            productos.add(p);
            return true;
        }
        return false;
    }
    public double calcularTotal(){
        double suma=0;
        for (Producto prod:productos){
            suma+=prod.getPrecio();
            if (prod instanceof ProductoFisico p){
                suma+=p.calcularEnvio();
            }
        }
        return suma;
    }
    //mostrar id del pedido,, mostrar la lista de productos mostrando tostring de cada uno
    //mostrar el total
    @Override
    public String toString() {
        StringBuilder cadena = new StringBuilder();

        // 🚀 Agregamos \n al final de cada línea para separar los renglones
        cadena.append("=====================================\n");
        cadena.append("Id del pedido: ").append(getIdPedido()).append("\n");
        cadena.append("-------------------------------------\n");

        for (Producto prod : productos) {
            // Cada producto ya tiene su propio formato, solo le damos un salto de línea
            cadena.append(prod.toString()).append("\n");
        }

        cadena.append("-------------------------------------\n");
        cadena.append("Total: $").append(calcularTotal()).append("\n");
        cadena.append("=====================================\n");

        return cadena.toString();
    }
}
