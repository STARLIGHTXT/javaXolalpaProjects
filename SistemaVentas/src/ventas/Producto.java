package ventas;

public class Producto {
    private String nombre;
    private double precio;
    private int stock;
    //CONSTRUCTOR
    public Producto(String nombre, double precio, int stock){
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
    //GETTERS Y SETTERS

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Error nombre";
            System.out.println("Error al introducir nombre...");
        }
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        }else {
            this.precio=0.0;
            System.out.println("Error al ingresar el precio...");
        }
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        if (stock>=0){
            this.stock = stock;
        }else {
            this.stock=0;
            System.out.println("Error al ingresar stock");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.printf("Nombre: %s | Precio: %.2f | Stock: %d",getNombre(),getPrecio(),getStock());
        System.out.println();
    }
    public boolean vender(int cantidad){
        if (cantidad>0 && cantidad<=getStock()){
            this.stock-=cantidad;
            return true;
        }
        return false;
    }
}
