public class Catalogo {
    private final int idLibro;
    private static int contador;
    private String tituloLibro;
    private String autor;
    private int anioLibro;
    private String genero;
    private Double resenia;
    //constructor
    public Catalogo(String tituloLibro,String autor,int anioLibro,String genero,Double resenia){
        idLibro=++contador;
        setTituloLibro(tituloLibro);
        setAutor(autor);
        setAnioLibro(anioLibro);
        setGenero(genero);
        setResenia(resenia);
    }
    //getters y setters

    public int getAnioLibro() {
        return anioLibro;
    }

    public void setAnioLibro(int anioLibro) {
        this.anioLibro = anioLibro;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public Double getResenia() {
        return resenia;
    }

    public void setResenia(Double resenia) {
        this.resenia = resenia;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    @Override
    public String toString() {
        return "Catalogo{" +
                "anioLibro=" + anioLibro +
                ", idLibro=" + idLibro +
                ", tituloLibro='" + tituloLibro + '\'' +
                ", autor='" + autor + '\'' +
                ", genero='" + genero + '\'' +
                ", resenia=" + resenia +
                '}';
    }
}
