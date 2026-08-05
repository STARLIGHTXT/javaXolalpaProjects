public class Par <K,V>{
    private final K clave;
    private V valor;
    public Par(K clave,V valor){
        this.clave=clave;
        this.valor=valor;
    }
    public K getClave() {
        return clave;
    }
    public V getValor() {
        return valor;
    }
    public void setValor(V valor) {
        this.valor = valor;
    }

    public String toString(){
        return "<Clave:"+getClave()+","+"Valor:"+getValor()+">";
    }
    public static void main(String[] args) {
        Par<String,Integer> nuevo=new Par<>("Edad",25);
        System.out.println(nuevo);
        Par<Double,String> nuevoPar=new Par<>(3.14,"PI");
        System.out.println(nuevoPar);
    }
}
