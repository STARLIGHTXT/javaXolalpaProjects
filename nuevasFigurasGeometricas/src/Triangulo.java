public class Triangulo extends Figura {
    //ATRIBUTOS
    private double base;
    private double altura;

    //CONSTRUCTOR
    public Triangulo(double base, double altura, String nombre) {
        super(nombre);
        setBase(base);
        setAltura(altura);
    }

    //GETTERS Y SETTERS
    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        } else {
            throw new IllegalArgumentException("Error al ingresar altura...");
        }
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if (base > 0) {
            this.base = base;
        } else {
            throw new IllegalArgumentException("Error al ingresar la base...");
        }
    }

    //METODOS
    @Override
    public double calculoArea() {
        return (getBase() * getAltura()) / 2;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=====TRIANGULO=====");
        super.mostrarInfo();
        System.out.println("Area: " + calculoArea() + " | Base: " + getBase() + " | Altura: " + getAltura());
    }
}
