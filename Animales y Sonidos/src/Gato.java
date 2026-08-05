public class Gato extends Animal{
    public Gato(String nombre){
        super(nombre);
    }
    @Override
    public void hacerSonido() {
        System.out.println("El gato: "+getNombre()+" ID: "+getId()+" maúlla: Miau Miau");
    }
    @Override
    public String toString() {
        return "ID: "+getId()+" Nombre: "+getNombre()+" Tipo: Gato";
    }
}
