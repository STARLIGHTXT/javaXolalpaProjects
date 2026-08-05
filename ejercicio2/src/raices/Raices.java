package raices;

public class Raices {
    private double a;
    private double b;
    private double c;
    //constructor
    public Raices(double a,double b,double c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    //setters y getters
    public double getA() {
        return this.a;
    }
    public void setA(double a) {
        this.a = a;
    }
    public double getB() {
        return this.b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getC() {
        return this.c;
    }

    public void setC(double c) {
        this.c = c;
    }
    //metodos

    private void obtenerRaices(){//imprime las 2 posibles soluciones
        double x1=(-b + Math.sqrt(getDiscriminante()))/(2*a);
        double x2=(-b - Math.sqrt(getDiscriminante()))/(2*a);
        System.out.println("Solucion X1:");
        System.out.println(x1);
        System.out.println("Solucion X2:");
        System.out.println(x2);
    }
    private void obtenerRaiz(){//imprime una raiz unica ,cuando solo se tenga una solucion
        double x=(-b)/(2*a);
        System.out.println("Solucion unica:");
        System.out.println(x);

    }
    private double getDiscriminante(){//debuelve el discriminante
        return Math.pow(b,2)-4*a*c;
    }
    private boolean tieneRaices(){//debuelve un booleano indicando  si hay dos soluciones, para esto el discriminante debe ser >=0
        if (getDiscriminante()>=0){
            return true;
        }
        return false;
    }
    private boolean tieneRaiz(){//devuelve un booleano que indique que solo se tiene una solucion, para esto el discriminante debe ser 0
        if (getDiscriminante()==0){
            return true;
        }
        return false;
    }
    public void calcular(){//muestra por consola las posibles soluciones o si no hay solucuion mostrarlo tambien
        if (tieneRaices()){
            obtenerRaices();
        }else if(tieneRaiz()){
            obtenerRaiz();
        }else {
            System.out.println("No tiene solucion...");
        }
    }
}
