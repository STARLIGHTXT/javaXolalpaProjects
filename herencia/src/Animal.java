public class Animal {
    protected String nombre;
    //CONSTRUCTOR
    public Animal(String nombre){
        this.nombre=nombre;
    }
    //GETTERS Y SETTERS no necesarios pero para no perder la costumbre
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
    //METODOS
    public void hacerSonido(){
        System.out.println("El animal hace un sonido");
    }
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre());
    }
}
