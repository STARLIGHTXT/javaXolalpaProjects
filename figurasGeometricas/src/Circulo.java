public class Circulo extends Figura {
    //ATRIBUTOS
    private double radio;
    //CONSTRUCTOR
    public Circulo(String nombre,double radio){
        super(nombre);
        setRadio(radio);
        //setNombre(nombre); no es necesario agregarlo para validacion porque al pasarle el campo al padre , este lo valida con sus getters y setters
        //colocar esta linea solo haría redundancia de codigo
    }
    //GETTERS Y SETTERS
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio) {
        if (radio>0){
            this.radio = radio;
        }else {
            this.radio=0;
            System.out.println("Error al ingresar el radio...");
        }
    }
    @Override
    public double calcularArea() {
        return Math.PI*getRadio()*getRadio();
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("Radio: %.2f%n",getRadio());
    }
}
