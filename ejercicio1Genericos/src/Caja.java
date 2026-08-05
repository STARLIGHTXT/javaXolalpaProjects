public class Caja <T>{
    private T contenido;
    //constructor
    public Caja(T contenido){
       setContenido(contenido);
    }
    //gwetters y setters
    public T getContenido() {
        return contenido;
    }
    public void setContenido(T contenido) {
        this.contenido = contenido;
    }
    //metodos
    public String toString(){
        return "Contenido de la caja:"+getContenido();
    }
}
