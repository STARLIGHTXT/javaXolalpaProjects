import java.util.IllegalFormatCodePointException;

public class Perro extends Animal{
    private String raza;
    //CONSTRUCTOR
     public Perro(String nombre,String raza) {
        super(nombre);//LLAMA AL CONSTRUCTOR DE LA CLASE PADRE  Y LE PASA EL NOMBRE
         setRaza(raza);
    }
    //GETTERS Y SETTERS
    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        if (!raza.isEmpty()){
            this.raza = raza;
        }else {
            this.raza="Raza";
            System.out.println("Error al ingresar la raza...");
        }
    }
    //METODOS
    @Override
    public void hacerSonido() {
         super.hacerSonido();//llama a la case hacer sonido de la clase padre  e imprime el mensaje original
        System.out.println("El perro "+getNombre()+" Ladra:Guau guau");// nombre es un atributo heredado de Animal
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Nombre: "+getNombre()+" Raza: "+getRaza());
    }
}
