public class Libro {
    //Atributos
    private String titulo;
    private String autor;
    private boolean prestado;
    //Constructor
    public Libro(String titulo,String autor){
        setTitulo(titulo);
        setAutor(autor);
        setPrestado(false);
    }
    //GETTERS Y SETTERS
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        if (!autor.isEmpty()){
            this.autor = autor;
        }else {
            this.autor="Autor";
            System.out.println("Error al ingresar el autor");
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
            this.titulo="Titulo";
            System.out.println("Error al ingresar el titulo");
        }
    }
    //METODOS
    public boolean prestar(){
        if (prestado==false){
            //no esta prestado
            return this.prestado=true;
        }
        //si ya esta prestado
        else{
                System.out.println("El libro ya ha sido prestado");
            return false;
        }
    }
    public void devolver(){
        this.prestado=false;
    }
    public void mostrarInfo(){
        System.out.println("Titulo: "+getTitulo()+" |  Autor: "+getAutor()+" | Prestado: "+((isPrestado())? "SI":"NO"));
    }
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote","Cervantes");
        libro1.prestar();
        libro1.mostrarInfo();
        libro1.prestar();
        libro1.prestar();
        libro1.mostrarInfo();
        libro1.prestar();
        libro1.mostrarInfo();
        libro1.devolver();
        libro1.mostrarInfo();
    }
}
