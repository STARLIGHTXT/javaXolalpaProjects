public  class Pelicula {
    private String titulo;
    private String genero;
    private int anio;
    private String director;
    private double calificacion;
    private String premio;
    //constructor
    public  Pelicula(String titulo,String genero,int anio,String director,double calificacion,String premio){
        setTitulo(titulo);
        setGenero(genero);
        setAnio(anio);
        setDirector(director);
        setCalificacion(calificacion);
        setPremio(premio);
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

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPremio() {
        return premio;
    }

    public void setPremio(String premio) {
        this.premio = premio;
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
        return "Pelicula{" +
                "anio=" + anio +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", director='" + director + '\'' +
                ", calificacion=" + calificacion +
                ", premio='" + premio + '\'' +
                '}';
    }
}
