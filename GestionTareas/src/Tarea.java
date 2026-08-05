public class Tarea {
    private String descripcion;
    private boolean completada;
    //CONSTRUCTOR
    public Tarea(String descripcion){
        this.completada=false;
        setDescripcion(descripcion);
    }
    //getters y setters
    public boolean isCompletada() {
        return completada;
    }
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        if (!descripcion.isEmpty()){
            this.descripcion = descripcion;
        }else {
            this.descripcion="AGREGAR DESCRIPCION";
            System.out.println("Error al ingresar descripcion...");
        }
    }
    //METODOS
    public void marcarCompletada(){
        this.completada=true;
    }
    public void mostrarInfo(){
        System.out.println("Tarea: "+getDescripcion()+" Estado: "+isCompletada());
    }
}
