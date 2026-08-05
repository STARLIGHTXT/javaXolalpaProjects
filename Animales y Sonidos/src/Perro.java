public class Perro extends Animal{
    //ATRIBUTOS
    //CONSTRUCTOR
    public Perro(String nombre){
        super(nombre);
    }
    //GETTERS Y SETTERS
    //METODOS

    @Override
    public void hacerSonido() {
        System.out.println("El perro: "+getNombre()+" ID: "+getId()+" ladra: guau guau");
    }

    @Override
    public String toString() {
        return "ID: "+getId()+" Nombre: "+getNombre()+" Tipo: Perro";
    }
}
