import java.util.List;

public class Persona {
    private String nombre;
    private  int edad;
    //constructor
    public Persona(){

    }
    public Persona(String nombre,int edad){
        setNombre(nombre);
        setEdad(edad);
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad<0 || edad>120){
            throw new IllegalArgumentException("Edad ingresafa fuera de rango permitido");
        }
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("Nombre no ingresado o vacio");
        }
        this.nombre = nombre;
    }
    //metodos e impleemnts
    public static void imprimirNombres(List<? extends Persona>lista){
        for (Persona per:lista){
            System.out.println(per.getNombre());
        }
    }
}
