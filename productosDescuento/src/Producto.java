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
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            throw new IllegalArgumentException("Error al ingresar nombre...");
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio>0){
            this.precio = precio;
        }else {
            throw new IllegalArgumentException("Error al ingresar el precio...");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock>=0){
            this.stock = stock;
        }else {
            throw new IllegalArgumentException("Error al ingresar stock");
        }
    }
    public abstract double aplicarDescuento(double porcentaje);
}
