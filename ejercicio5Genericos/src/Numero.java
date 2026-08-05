public class Numero <T extends Number>{
    private T valor;
    public Numero(T valor){
        this.valor=valor;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }
    public double obtenerValor(){
        return valor.doubleValue();
    }
}
