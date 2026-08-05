public class Figura {
    //ATRIBUTOS
    private String nombre;
    //CONSTRUCTOR
    public Figura(String nombre){
        setNombre(nombre);
    }
    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="NO NAME";
            System.out.println("Error al ingresar nombre");
        }
    }
    //METODOS
    public double calcularArea(){
        return 0.0;
    }
    public  void mostrarInfo(){
        System.out.println();
        System.out.printf("Nombre: %s | Area calculada: %.2f%n",getNombre(),calcularArea());
    }
}
