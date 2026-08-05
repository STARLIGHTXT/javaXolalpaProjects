public abstract class Material {
    private String titulo;
    private int anio;
    private boolean prestado;
    //CONSTRUCTOR
    public Material(String titulo,int anio){
        setTitulo(titulo);
        setAnio(anio);
        this.prestado=false;
    }
    //GETTERS Y SETTERS

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio>0){
            this.anio = anio;
        }else {
            throw new IllegalArgumentException("Error al ingresar año...");
        }
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (!titulo.isEmpty()){
            this.titulo = titulo;
        }else {
            throw new IllegalArgumentException("Error al ingresar titulo...");
        }
    }
    //METODOS E IMPLEMENGTACIONES
    public  boolean prestar(){
        if (!isPrestado()){//si prestado esta en true cambiarlo a false
            setPrestado(true);
            return true;
        }
        return false;
    }
    public boolean devolver(){
        if (isPrestado()){
            setPrestado(false);
            return true;//indica que el prestamo se devolvio
        }
        return false;//indica que el prestamo no se devolvió
    }
    //tipo de material libros o revistas
    public abstract String getTipo();
}
