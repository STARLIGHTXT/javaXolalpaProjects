public class Rectangulo extends Figura {
    //metodos
    private double base;
    private double altura;

    //constructor
    public Rectangulo(double base, double altura, String nombre) {
        super(nombre);
        setBase(base);
        setAltura(altura);
        //El nombre no lo pongo porque el nombre que ingresa el usuario se autentica en el padre
    }

    //getters y setters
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
            throw new IllegalArgumentException("Error al ingresar base...");
        }
    }

    //metodos
    @Override
    public double calculoArea() {
        return getBase() * getAltura();
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=====RECTANGULO=====");
        super.mostrarInfo();
        System.out.println("Base: " + getBase() + " | Altura: " + getAltura() + " | Area: " + calculoArea());
    }
}
