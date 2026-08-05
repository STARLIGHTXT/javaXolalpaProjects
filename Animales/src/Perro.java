public class Perro extends Animal implements Sonoro,Entrenable{
    private String raza;
    //CONSTRUCTOR
    public Perro(String nombre,int edad,String raza){
        super(nombre,edad);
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
            throw new IllegalArgumentException("Error al introducir la raza...");
        }
    }
    //implementaciones y metodos

    @Override
    public void emitirSonido() {
        System.out.println("Guau Guau");
    }
    @Override
    public void realizarTruco() {
        System.out.println("El perro da la pata.");
    }

}
