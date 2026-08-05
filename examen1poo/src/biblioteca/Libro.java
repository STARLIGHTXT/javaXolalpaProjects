package biblioteca;

public class Libro {
    //atributos
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean prestado;
    //constructor
    public Libro(String titulo,String autor,int anioPublicacion){//investigar las validaciones en el constructor setTitulo(titulo), aun no las implementaré aqui pero para el siguiente ya lo haré
        this.titulo=titulo;
        this.autor=autor;
        this.anioPublicacion=anioPublicacion;
        this.prestado=false;
    }
    //GETTERS y SETTERS

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo!=null && !titulo.isBlank()){
            this.titulo = titulo;
        }else {
            System.out.println("Error: El titulo no es correcto...");
        }
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String autor) {
        if (autor!=null && !autor.isBlank()){
            this.autor = autor;
        }else {
            System.out.println("Error: El autor no es correcto...");
        }
    }

    public int getAnioPublicacion() {
        return this.anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion>=1500 && anioPublicacion<=2026){
            this.anioPublicacion=anioPublicacion;
        }else {
            System.out.println("Error: las fechas estan fuera de rango...");
        }
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
    //METODOS
    private boolean prestar(){
        if (this.prestado==false){
            this.prestado=true;
            return true;
        }else {
            return false;
        }
    }
    private boolean devolver(){
        if (prestado==true){//prestado esta inicializado en false , pero esto se puede cambiar, si prestado es true
            this.prestado=false;//cambio de estado a false
            return true;//regreso true que indica que la devolucion fue exitosa
        }else {
            return false;//El libro no estaba prestado
        }
    }
    public void mostrarInfo(){
        System.out.println("Nombre del autor: "+this.autor+" Titulo del libro: "+this.titulo+" Año de publicacion: "+this.anioPublicacion+" El libro esta prestado? :"+this.prestado);
    }
}
