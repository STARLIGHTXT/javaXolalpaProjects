public class Libro extends Material{
    private String autor;
    //CONSTRUCTOR
    public Libro(String titulo,int anio,String autor){
        super(titulo, anio);
        setAutor(autor);
    }
    //getters y setters

    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        if (!autor.isEmpty()){
            this.autor = autor;
        }else {
            throw new IllegalArgumentException("Error al ingresar autor");
        }
    }
    //metodos e implementaciones
    @Override
    public String getTipo() {
        return "Libro";
    }
}
