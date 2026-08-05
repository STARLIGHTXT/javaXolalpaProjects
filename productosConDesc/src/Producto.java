public class Producto {
    private String nombreProd;
    private double precioNormal;
    private int stock;
    private Double precioConDescuento;
    //constructor

    public Producto(String nombreProd,Double precioNormal,int stock, Double precioConDescuento) {
        this.nombreProd = nombreProd;
        this.precioConDescuento = precioConDescuento;
        this.stock = stock;
        this.precioNormal=precioNormal;
    }
    //getters y setters


    public Double getPrecioNormal() {
        return precioNormal;
    }

    public void setPrecioNormal(Double precioNormal) {
        this.precioNormal = precioNormal;
    }

    public String getNombreProd() {
        return nombreProd;
    }

    public void setNombreProd(String nombreProd) {
        this.nombreProd = nombreProd;
    }

    public Double getPrecioConDescuento() {
        return precioConDescuento;
    }

    public void setPrecioConDescuento(Double precioConDescuento) {
        this.precioConDescuento = precioConDescuento;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    //metodos

    @Override
    public String toString() {
        return "Producto{" +
                "nombreProd='" + nombreProd + '\'' +
                ", precioNormal=" + precioNormal +
                ", stock=" + stock +
                ", precioConDescuento=" + precioConDescuento +
                '}';
    }
}
