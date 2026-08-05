public class Libro {
    private String titulo;
    private String autor;
    private  String genero;
    private int anio;
    private double calificacion;
    //constructor
    public Libro(String titulo,String autor,String genero,int anio,double calificacion){
        setTitulo(titulo);
        setAutor(autor);
        setGenero(genero);
        setAnio(anio);
        setCalificacion(calificacion);
    }
    //getters y setters

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    //metodos

    @Override
    public String toString() {
        return "Libro{" +
                "anio=" + anio +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", genero='" + genero + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }
}
