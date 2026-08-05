public class Libro {
    private String titulo;
    private int anio;
    private double calificacion;
    //constructor
    public Libro(String titulo,int anio,double calificacion){
        setTitulo(titulo);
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

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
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
        return "Libros{" +
                "anio=" + anio +
                ", titulo='" + titulo + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }
}
