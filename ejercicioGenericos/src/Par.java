 class Par <T,U>{
    private T primero;
    private U segundo;
    //constructor
    public Par(T primero,U segundo){
        setPrimero(primero);
        setSegundo(segundo);
    }
    public T getPrimero() {
        return primero;
    }
    public void setPrimero(T primero) {
        this.primero = primero;
    }
    public U getSegundo() {
        return segundo;
    }
    public void setSegundo(U segundo) {
        this.segundo = segundo;
    }
    //METODOS
    public Par<T,U> obtenerPar(){
        return this;
    }
    public static void main(String[] args) {
        Par<String,Integer> nuevoPar=new Par<>("Edad",25);
        System.out.println("<"+nuevoPar.getPrimero()+","+nuevoPar.getSegundo()+">");
        Par<Double,String> otroPar=new Par<>(3.14,"PI");
        System.out.println("<"+otroPar.getPrimero()+","+otroPar.getSegundo()+">");
    }
}