public class Producto {
    private String nombre;
    private String categoria;
    private int stock;
    private double precio;
    //constructor
    public Producto(String nombre,String categoria,int stock,double precio){
        setNombre(nombre);
        setCategoria(categoria);
        setStock(stock);
        setPrecio(precio);
    }
    //getters y setters

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
    //metodos

    @Override
    public String toString() {
        return "Producto{" +
                "categoria='" + categoria + '\'' +
                ", nombre='" + nombre + '\'' +
                ", stock=" + stock +
                ", precio=" + precio +
                '}';
    }
}
