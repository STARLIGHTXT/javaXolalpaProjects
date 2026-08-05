package persona;

public class Persona {
    private String nombre;
    private String apellido;
    //constructor
    public Persona(String nombre , String apellido){
        this.nombre=nombre;
        this.apellido=apellido;
    }
    //getters y setters
    public String getNombre() {
        return this.nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    //metodos
    public void muestraNombre(){
        System.out.println("Nombre: "+this.nombre+" Apellido: "+this.apellido);
    }
}
