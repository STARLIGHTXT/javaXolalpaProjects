public class Par <T,U>{
    private T primero;
    private U segundo;
    //constructor
    public Par(T primero,U segundo){
        setPrimero(primero);
        setSegundo(segundo);
    }
//getters y setters
    public T getPrimero() {
        return primero;
    }

    public void setPrimero(T primero) {
        if (primero==null){
            throw new IllegalArgumentException("Formato introducido no valido");
        }
        this.primero = primero;
    }

    public U getSegundo() {
        return segundo;
    }

    public void setSegundo(U segundo) {
        if (segundo==null){
            throw new IllegalArgumentException("Formato introducido no valido");
        }
        this.segundo = segundo;
    }
    //metodos
    public String toString(){
        return "Primero:"+getPrimero()+" | Segundo:"+getSegundo();
    }
}
