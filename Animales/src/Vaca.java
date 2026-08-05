public class Vaca extends Animal implements Sonoro{
    //constructor
    public Vaca(String nombre,int edad){
        super(nombre,edad);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Muuu");
    }
}
