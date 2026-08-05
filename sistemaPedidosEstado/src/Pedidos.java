public class Pedidos {
    private final int noPedido;
    private static int contador;
    private String nombre;
    private String fechaPedido;
    private String fechaEntrega;
    //constructor
    public Pedidos(String nombre,String fechaPedido,String fechaEntrega){
        noPedido=++contador;
        setNombre(nombre);
        setFechaPedido(fechaPedido);
        setFechaEntrega(fechaEntrega);
    }
    //getters y setters

    public int getNoPedido() {
        return noPedido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(String fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
}
