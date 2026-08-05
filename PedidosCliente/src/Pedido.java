public class Pedido {
    private int idPedido;
    private String nombreCliente;
    private Double totalPedido;
    //Constructor
    public Pedido(int idPedido,String nombreCliente,Double totalPedido){
        setIdPedido(idPedido);
        setNombreCliente(nombreCliente);
        setTotalPedido(totalPedido);
    }
    //getters y setters

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Double getTotalPedido() {
        return totalPedido;
    }

    public void setTotalPedido(Double totalPedido) {
        this.totalPedido = totalPedido;
    }
    //metodos

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", totalPedido=" + totalPedido +
                '}';
    }
}
