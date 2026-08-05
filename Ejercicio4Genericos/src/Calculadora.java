public class Calculadora<T extends Number> {
    private T numero;
    public Calculadora(T numero){
        this.numero=numero;
    }
    //getters y setters

    public T getNumero() {
        return numero;
    }

    public void setNumero(T numero) {
        this.numero = numero;
    }
    //METODOS
    public double cuadrado(){
       return numero.doubleValue()*numero.doubleValue();
    }
    public double cubo(){
        return numero.doubleValue()*numero.doubleValue()*numero.doubleValue();
    }
    public String toString(){
        return "Numero: "+getNumero()+" | Cuadrado: "+cuadrado()+" | Cubo:"+cubo();
    }

    public static void main(String[] args) {
        Calculadora<Integer> numero=new Calculadora<>(5);
        //System.out.println("Cuadrado de:"+ numero.getNumero()+" es:"+numero.cuadrado()+" El cubo es :"+numero.cubo());
        System.out.println(numero);
        Calculadora<Double> numeroDouble=new Calculadora<>(2.5);
        System.out.println(numeroDouble);
        // Calculadora<String> cadena=   da error
    }
}
