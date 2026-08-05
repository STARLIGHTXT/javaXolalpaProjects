public class Menu {
    public static void main(String[] args) {
        Calculadora<Integer>calculadora1=new Calculadora<>(5);
        Calculadora<Double>calculadora2=new Calculadora<>(3.5);
        System.out.println("=====CALCULADORA INTEGER=====");
        System.out.println(calculadora1+"\n"+"Cuadrado:"+calculadora1.cuadrado()+"\nCubo:"+calculadora1.cubo()+"\nRaiz:"+calculadora1.raiz());
        System.out.println("=====CALCULADORA DOUBLE=====");
        System.out.println(calculadora2+"\n"+"Cuadrado:"+calculadora2.cuadrado()+"\nCubo:"+calculadora2.cubo()+"\nRaiz:"+calculadora2.raiz());
    }
}
