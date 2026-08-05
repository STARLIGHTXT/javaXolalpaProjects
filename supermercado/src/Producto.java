public class Producto {
    private String nombreProducto;
    private String categoria;
    private int cantidad;
    private double precio;
    //constructor
    public Producto(String nombreProducto,String categoria,int cantidad,double precio){
        setNombreProducto(nombreProducto);
        setCategoria(categoria);
        setCantidad(cantidad);
        setPrecio(precio);
    }
    //getters y setters

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    //metodos

    @Override
    public String toString() {
        return "Producto{" +
                "cantidad=" + cantidad +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precio=" + precio +
                '}';
    }
}
