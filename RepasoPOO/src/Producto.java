public abstract class Producto {
    private String nombre;
    private double precio;
    private int stock;
    //constructor
    public Producto(String nombre,double precio,int stock){
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
    //getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no ingresado");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<0){
            throw new IllegalArgumentException("Precio ingresado no valido");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock<0){
            throw new IllegalArgumentException("Stock ingresado no valido");
        }
        this.stock = stock;
    }
    //metodos
    public boolean tieneStock(){
        if (stock>0){
            return true;
        }
        return false;
    }
    public abstract  double calcularPrecioFinal();

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
