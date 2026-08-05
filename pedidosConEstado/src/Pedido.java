public class Pedido {
    private final int idpedido;
    private static int contador;
    private String nombre;
    private double total;
    private String entregado;
    private String fecha;
    //constructor
    public Pedido(String nombre,double total,String entregado,String fecha){
        idpedido=++contador;
        setNombre(nombre);
        setTotal(total);
        setEntregado(entregado);
        setFecha(fecha);
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Pedido.contador = contador;
    }

    public String getEntregado() {
        return entregado;
    }

    public void setEntregado(String entregado) {
        this.entregado = entregado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getIdpedido() {
        return idpedido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    //metodos

    @Override
    public String toString() {
        return "Pedido{" +
                "entregado='" + entregado + '\'' +
                ", idpedido=" + idpedido +
                ", nombre='" + nombre + '\'' +
                ", total=" + total +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
