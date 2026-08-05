package biblioteca;

public class Biblioteca {

    private Libro[] libros;
    private int cantidad;
    //constructor
    public Biblioteca(){
        this.libros=new Libro[10];
        this.cantidad=0;
    }
    public void agregarLibro(Libro nuevoLibro){
        if (this.libros.length>=10){
            System.out.println("Error, no se puede agregar mas de 10 libros...");
            return;
        }else {

        }
    }

}
