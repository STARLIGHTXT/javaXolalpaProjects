public class Persona {
    //atributos
    private String nombre;
    private int edad;
    //constructor
    public Persona(String nombre,int edad){
        setEdad(edad);
        setNombre(nombre);
    }
    //getters y setters
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (edad>=0 && edad<120){
            this.edad = edad;
        }else {
            this.edad=0;
            System.out.println("Error al ingresar la edad...");
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="NOMBRE";
            System.out.println("Error al ingresar el  nombre...");
        }
    }
    //METODOS
    public  void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+" Edad: "+getEdad());
    }
    public static void main(String[] args) {
        Persona persona=new Persona("Carlos",26);
        Persona persona1 = new Persona("Daminan",-8);
        persona.mostrarInfo();
        persona1.mostrarInfo();
    }
}
