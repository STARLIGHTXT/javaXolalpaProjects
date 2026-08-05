import java.util.ArrayList;

public class Producto {
    private String nombre;
    private double precio;
    private int stock;
    //constructor
    public Producto(String nombre,double precio,int stock){
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
    //SETTERS Y GETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Nombre";
            System.out.println("Error al introducir nombre");
        }
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio>0.0){
            this.precio = precio;
        }else {
            this.precio=0.0;
            System.out.println("Error al introducir el precio");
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
            System.out.println("Error al ingresar el stock");
        }
    }
    //METODOS
    //agregar un producto
    //No pueden repetirse nombres aca solo va la validacion de que los nombres
    //no se repitan en algun momento
    public boolean agregarProducto(ArrayList<Producto> productos){
        //recorrer el Arraylist y comparar los valores ingresados con todos los objetos dentro del arraylist
        for (Producto pruct:productos){
            if (pruct.getNombre().equalsIgnoreCase(getNombre())){
                return true;
            }
        }
        productos.add(this);
        return false;
    }
    //Mostrar todos los productos
    //se debe usar un metood que recorra el arraylist
    public void mostrarProductos(){
        System.out.println("Nombre: "+getNombre()+"| Precio: "+getPrecio()+"| Stock: "+getStock());
    }
    //buscar producto por nombre
    //recibir el arraylist y el nombre asignado por el usuario
    public Producto buscarProductoPorNombre(String nombreBuscado,ArrayList<Producto> productos){
        for (Producto produ:productos){
            if (produ.getNombre().equalsIgnoreCase(nombreBuscado)){
                produ.mostrarProductos();
                return produ;
            }
        }
        return null;
    }
    //Eliminar producto por nombre
    public void eliminarProductoPorNombre(String nombreEliminar,ArrayList<Producto>productos){
        for (Producto product:productos){
            if (nombreEliminar.equalsIgnoreCase(product.getNombre())){
                productos.remove(product);
                System.out.println("Producto eliminado correctamente");
                return;
            }
        }
        System.out.println("No se pudo eliminar el producto");
    }
}
