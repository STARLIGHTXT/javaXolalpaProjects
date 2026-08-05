import java.util.ArrayList;

public class Biblioteca {
    private Libro[] libros;
    private int contador;
    ArrayList<Libro> arregloDeLibros=new ArrayList<>();
    //Constructor
    public Biblioteca() {
        libros = new Libro[5];
        this.contador = 0;
    }
    //GETTERS Y SETTERS NO NECESARIOS
    //METODOS
    //cada que el metodo es llamado el contador aumenta , no es necesario el uso de un for
    public boolean agregarLibro(Libro libro) {
        arregloDeLibros.add(libro);
        return true;
//        if (this.contador < 5) {
//            this.libros[this.contador] = libro;
//            contador++;
//            //System.out.println("Libro agregado...");
//            return true;
//        } else {
//            System.out.println("No hay espacio...");
//            return false;
//        }
    }
    public void mostrarTodos(){
        for (int i=0;i<this.contador;i++){
            libros[i].mostrarInfo();
        }
    }
    public Libro buscarPorTitulo(String titulo) {
        Libro referencia=null;
        for (int i=0;i<this.contador;i++){
            if (libros[i].getTitulo().equalsIgnoreCase(titulo)){
                referencia=libros[i];
                return referencia;
            }
        }
       return null;
    }
    public boolean eliminarLibroPorTitulo(String titulo){
        for (int i=0;i<this.contador;i++){
            if (libros[i].getTitulo().equalsIgnoreCase(titulo)){
                for (int j=i;j<this.contador-1;j++){
                    libros[j]=libros[j+1];
                }
                libros[this.contador-1]=null;
                contador--;
                return true;
            }
        }
        return false;
    }
}