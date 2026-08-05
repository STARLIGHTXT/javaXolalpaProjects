public class Productos {
    private String  nombre;
    private  double precio;
    private String categoria;
    private int stock;
    //constructor
//    public Productos(){
//
//    }
    public Productos(String nombre,double precio,String categoria,int stock){
        setNombre(nombre);
        setPrecio(precio);
        setCategoria(categoria);
        setStock(stock);
    }
    //getters y setters

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria.isEmpty()){
            throw new IllegalArgumentException("Categoría no ingresada");
        }
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no ha sido ingresado");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0){
            throw new IllegalArgumentException("Precio no valido");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock<0){
            throw new IllegalArgumentException("Stock no valido");
        }
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Productos{" +
                "categoria='" + categoria + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
