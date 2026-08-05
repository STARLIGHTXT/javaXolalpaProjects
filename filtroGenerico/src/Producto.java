public class Producto {
    //ATRIBUTOS
    private String nombre;
    private double precio;
    private  int stock;
    //constructor
    public Producto(String nombre,double precio,int stock){
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre es un campo vacio");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0){
            throw new IllegalArgumentException("El precio ingresado es incorrecto");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock<=0){
            throw new IllegalArgumentException("El valor de stock no es valaido");
        }
        this.stock = stock;
    }
    //metodos e implementaciones

}
