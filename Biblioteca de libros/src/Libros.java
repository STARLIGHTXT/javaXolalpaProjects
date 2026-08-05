public class Libros {
    private String titulo;
    private  String autor;
    private int anioPublicacion;
    private String genero;
    //constructor
    public Libros(String titulo,String autor,int anioPublicacion,String genero){
        setTitulo(titulo);
        setAutor(autor);
        setAnioPublicacion(anioPublicacion);
        setGenero(genero);
    }
    //getters y setters

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion<1500 || anioPublicacion>2026){
            throw new IllegalArgumentException("Año de publicacion incorrecto");
        }
        this.anioPublicacion = anioPublicacion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor.trim().isEmpty()){
            throw new IllegalArgumentException("No se ha ingresado un autor");
        }
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero.trim().isEmpty()){
            throw new IllegalArgumentException("El genero no se ha introducido");
        }
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo.trim().isEmpty()){
            throw new IllegalArgumentException("Titulo no ingresado");
        }
        this.titulo = titulo;
    }
    //metodos

    @Override
    public String toString() {
        return "Libros{" +
                "anioPublicacion=" + anioPublicacion +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", genero='" + genero + '\'' +
                '}';
    }
}