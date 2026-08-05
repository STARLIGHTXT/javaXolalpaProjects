public class Producto {
    //atributos
    private String nombre;
    private double precio;
    //constructor
    public Producto(String nombre,double precio){
        setNombre(nombre);
        setPrecio(precio);
    }
    //getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Nombre";
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio>=0.0){
            this.precio = precio;
        }else {
            System.out.println("Error.");
            this.precio=0.0;
        }
    }
    //metodos
    public void mostrarPrecio(){
        System.out.println("Nombre: "+getNombre()+" Precio: "+getPrecio());
    }
}
