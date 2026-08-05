public class Calculadora <T extends Number>{
    private T numero;
    //constructor
    public Calculadora(T numero){
        setNumero(numero);//no es necesario pero aun asi lo pongo
    }
    //getters y setters

    public T getNumero() {
        return numero;
    }

    public void setNumero(T numero) {
        this.numero = numero;
    }
    //metodos e implementaciones
    public double cuadrado(){
       return Math.pow(getNumero().doubleValue(),2);
    }
    public double cubo(){
        return Math.pow(getNumero().doubleValue(),3);
    }
    public double raiz(){
        return Math.sqrt(getNumero().doubleValue());
    }
    public String toString(){
        return "Numero:"+getNumero();
    }
}
