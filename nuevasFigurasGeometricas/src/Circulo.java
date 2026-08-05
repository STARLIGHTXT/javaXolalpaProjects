public class Circulo extends Figura {
    //ATRIBUTOS
    private double radio;

    //CONSTRUCTOR
    public Circulo(double radio, String nombre) {
        super(nombre);
        setRadio(radio);
    }

    //GETTERS Y SETTERS
    public double getRadio() {
        return this.radio;
    }

    public void setRadio(double radio) {
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio no puede ser negativo...");
        } else {
            this.radio = radio;
        }
    }

    //METODOS
    @Override
    public double calculoArea() {
        return Math.PI * getRadio() * getRadio();
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=====CIRCULO=====");
        super.mostrarInfo();
        System.out.println("Area: " + calculoArea() + " | Radio: " + getRadio());
    }
}