public class Gato extends Animal implements Sonoro,Entrenable{
    private String color;
    //CONSTRUCTOR
    public Gato(String nombre,int edad,String color){
        super(nombre,edad);
        setColor(color);
    }
    //GETTERS Y SETTERS

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (!color.isEmpty()){
            this.color = color;
        }else {
            throw new IllegalArgumentException("Error al introducir color...");
        }
    }
    //IMPLEMENTACIONES

    @Override
    public void emitirSonido() {
        System.out.println("Miau Miau");
    }

    @Override
    public void realizarTruco() {
        System.out.println("El gato ronronea...");
    }
}
