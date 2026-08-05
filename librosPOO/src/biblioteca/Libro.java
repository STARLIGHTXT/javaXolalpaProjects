package biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    //constructor
    public Libro(String titulo,String autor,int numeroPaginas){
        this.titulo=titulo;
        this.autor=autor;
        this.numeroPaginas=numeroPaginas;
    }
    //getters y setters
    public String getTitulo() {
        return this.titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return this.numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
    //metodos
    public String toString(){
        return "El libro "+this.titulo+" Creado por el autor "+this.autor+" tiene "+this.numeroPaginas+" paginas";
    }
}
