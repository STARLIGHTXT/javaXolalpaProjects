public class Producto {
    private String nombreProducto;
    private String categoria;
    private double precioNormal;
    private int stock;
    private Double precioConDescuento;
    //constructor
     public Producto(String nombreProducto,String categoria,double precioNormal,int stock,Double precioConDescuento){
         setNombreProducto(nombreProducto);
         setCategoria(categoria);
         setPrecioNormal(precioNormal);
         setStock(stock);
         setPrecioConDescuento(precioConDescuento);
    }
    //getters y setters

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Double getPrecioConDescuento() {
        return precioConDescuento;
    }

    public void setPrecioConDescuento(Double precioConDescuento) {
        this.precioConDescuento = precioConDescuento;
    }

    public double getPrecioNormal() {
        return precioNormal;
    }

    public void setPrecioNormal(double precioNormal) {
        this.precioNormal = precioNormal;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    //metodos
    public double precioConDescuentoGen(){
         return (getPrecioConDescuento()==null)? getPrecioNormal():getPrecioConDescuento();
    }

    @Override
    public String toString() {
        return "Producto{" +
                "categoria='" + categoria + '\'' +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", precioNormal=" + precioNormal +
                ", stock=" + stock +
                ", precioConDescuento=" + precioConDescuento +
                '}';
    }
}
