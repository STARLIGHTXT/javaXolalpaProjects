public class Libro {
    private String titulo;
    private String autor;
    //constructor:
    public Libro(String titulo,String autor){
        setTitulo(titulo);
        setAutor(autor);
    }
    //setters y getters
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        if (!autor.isEmpty()){
            this.autor = autor;
        }else {
            this.autor="AUTOR";
            System.out.println("ERROR AL INGRESAR AUTOR");
        }
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        if (!titulo.isEmpty()){
            this.titulo = titulo;
        }else {
            this.titulo="Titulo";
            System.out.println("ERROR AL INGRESAR TITULO");
        }
    } 
    //METODOS
    public void mostrarInfo(){
        System.out.println("Titulo: "+getTitulo()+" | Autor: "+getAutor());
    }
}