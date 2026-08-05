public class Animal {
    //Atributos
    private String nombre;
    private final int id;
    private static int contador;
    //Constructor
    public Animal(String nombre){
        this.id=++Animal.contador;//la variable aumenta cada que el constructor es usado , el valor lo pasa a this.id que no tiene ningun valor y que tampoco puede cambiar su valor
        //el unico que cambia su valor es el contador y por ser static se comporta como un a variable global  que pertenece a la clase , sinembargo no se puede acceder
        //a esta mediante otras clases devido a su modificador de acceso, así que solo se aumenta si se agrega un animal nuevo y asigna ese valor de id a un animal
        setNombre(nombre);
    }
    //GETTERS Y SETTERS
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Animal";
            System.out.println("Error al introducir nombre");
        }
    }
    //METODOS
    public void hacerSonido(){
        System.out.println("El animal hace un sonido generico");
    }

    public String toString(){
        return "Nombre: "+getNombre();
    }
}
