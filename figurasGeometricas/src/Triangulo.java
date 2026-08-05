public class Triangulo extends Figura{
    //ATRIBUTOS
    private double base;
    private double altura;
    //CONSTRUCTOR
    public Triangulo(String nombre,double base,double altura){
        super(nombre);
        setBase(base);
        setAltura(altura);
    }
    //GETTERS Y SETTERS
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        if (altura>0){
            this.altura=altura;
        }else {
            this.altura = 1.0;
            System.out.println("Error al introducir altura...");
        }
    }
    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        if (base>0){
            this.base=base;
        }else {
            this.base = 1.0;
            System.out.println("Error al introducir base...");
        }
    }
    //METODOS
    @Override
    public double calcularArea() {
        return (getBase()*getAltura())/2;
    }
    @Override
    public void mostrarInfo() {
        System.out.println();
        super.mostrarInfo();
        System.out.printf("Base: %.2f%n | Altura: %.2f%n",getBase(),getAltura());
        System.out.println();
    }
}
