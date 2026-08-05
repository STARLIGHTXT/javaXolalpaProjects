public class Venta {
    private String nombreArticulo;
    private String vendedor;
    private int stock;
    private double precio;
    //constructor
    public Venta(String nombreArticulo,String vendedor,int stock,double precio){
        setNombreArticulo(nombreArticulo);
        setVendedor(vendedor);
        setStock(stock);
        setPrecio(precio);
    }
    //getters y setters

    public String getNombreArticulo() {
        return nombreArticulo;
    }

    public void setNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = nombreArticulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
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
        return "Venta{" +
                "nombreArticulo='" + nombreArticulo + '\'' +
                ", vendedor='" + vendedor + '\'' +
                ", stock=" + stock +
                ", precio=" + precio +
                '}';
    }
}
