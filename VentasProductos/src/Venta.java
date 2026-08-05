public class Venta {
    private String producto;
    private String vendedor;
    private int cantidad;
    private double precioUnitario;
    //constructor
    public Venta(String producto,String vendedor,int cantidad,double precioUnitario){
        setProducto(producto);
        setVendedor(vendedor);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
    }
    //getters y setters

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }
    //metodos

    @Override
    public String toString() {
        return "Ventas{" +
                "cantidad=" + cantidad +
                ", producto='" + producto + '\'' +
                ", vendedor='" + vendedor + '\'' +
                ", precioUnitario=" + precioUnitario +
                '}';
    }
}
