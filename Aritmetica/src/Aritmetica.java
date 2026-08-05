import java.io.OutputStream;

public class Aritmetica {
    int operando1=0;
    int operando2=0;

    void sumar(){
        int resultado=operando1+operando2;
        System.out.println("Resultado de la suma: "+resultado);
    }
    void restar(){
        int resultado=operando1-operando2;
        System.out.println("Resultado de la resta: "+resultado);
    }
    void multiplicar(){
        int resultado=operando1*operando2;
        System.out.println("Resultado de la multiplicacion: "+resultado);
    }
    public static void main(String[] args) {
        Aritmetica resSuma=new Aritmetica();
        //asignando valores a la suma
        resSuma.operando1=5;
        resSuma.operando2=10;
        resSuma.sumar();
        resSuma.restar();
        resSuma.multiplicar();
    }
}
