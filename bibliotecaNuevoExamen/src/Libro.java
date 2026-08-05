public class Libro {
    //ATRIBUTOS
    private String libro;
    private String autor;
    private  boolean prestado;
    //CONSTRUCTOR
    public Libro(String libro,String autor){
        setAutor(autor);
        setLibro(libro);
        this.prestado=false;
    }
    //GETTERS Y SETTERS
    public String getAutor() {
        return this.autor;
    }
    public void setAutor(String autor) {
        if (!autor.isEmpty()){
            this.autor = autor;
        }else {
            this.autor="ERROR AUTOR";
            System.out.println("Error al introducri autor");
        }
    }
    public String getLibro() {
        return this.libro;
    }
    public void setLibro(String libro) {
        if (!libro.isEmpty()){
            this.libro = libro;
        }else {
            this.libro="ERROR LINRO";
            System.out.println("Error al introducir libro");
        }
    }
    public boolean isPrestado() {
        return this.prestado;
    }
    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
    //METODOS
    public void prestar(){
        if (!this.prestado){
            this.prestado=true;
            System.out.println("El libro ha sido prestado correctamente");
        }
    }
    public void devolver(){
        if (this.prestado){
            this.prestado=false;
            System.out.println("Libro devuelto correctamente");
        }
    }
    public String toString() {
        return "Titulo: "+getLibro()+" | Autor: "+getAutor()+"| Prestado: "+isPrestado();
    }
}
