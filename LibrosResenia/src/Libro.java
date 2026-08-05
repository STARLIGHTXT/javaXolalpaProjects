public class Libro {
    private String titulo;
    private String autor;
    private int anio;
    private double calificacion;
    private String ramaLiteraria;
    //constructor
    public Libro(String titulo,String autor,int anio,double calificacion,String ramaLiteraria){
        setTitulo(titulo);
        setAutor(autor);
        setAnio(anio);
        setCalificacion(calificacion);
        setRamaLiteraria(ramaLiteraria);
    }
    //getters y setters


    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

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

    public String getRamaLiteraria() {
        return ramaLiteraria;
    }

    public void setRamaLiteraria(String ramaLiteraria) {
        this.ramaLiteraria = ramaLiteraria;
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
                ", ramaLiteraria='" + ramaLiteraria + '\'' +
                '}';
    }
}
