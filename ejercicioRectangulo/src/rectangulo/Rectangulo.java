package rectangulo;

public class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base,double altura){
        if (this.base>0 && this.altura>0){
            this.base=base;
            this.altura=altura;
        }else {
            System.out.println("Error...");
        }
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if (this.base>0){
            this.base = base;
        }else {
            System.out.println("Error...");
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (this.altura>0){
            this.altura = altura;
        }else {
            System.out.println("Error...");
        }
    }
}
