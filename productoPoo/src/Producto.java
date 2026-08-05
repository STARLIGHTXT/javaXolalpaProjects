public class Producto {
    private String nombre;
    private double precio;
    //constructor
    public Producto(String nombre,double precio){
        setNombre(nombre);
        setPrecio(precio);
    }
    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="NOMBRE";
            System.out.println("Error al introducir el nombre");
        }
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio>=0.0){
            this.precio = precio;
        }else {
            this.precio=0.0;
            System.out.println("Error al introducir el precio");
        }
    }
    //metodos
    public void mostrarInfo(){
        System.out.printf("Nombre: %s | Precio: %.2f%n",getNombre(),getPrecio());
    }
}
