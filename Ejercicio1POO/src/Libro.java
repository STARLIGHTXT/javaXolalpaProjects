public class Libro {
    String titulo;
    String autor;
    int paginas;
    boolean leido;
    //constructor
    public Libro(String titulo,String autor,int paginas,boolean leido){
        this.titulo=titulo;
        this.autor=autor;
        this.paginas=paginas;
        this.leido=leido;
    }
    //metodos
    void mostrarInfo(){
        System.out.println("Titulo: "+titulo+" Autor: "+autor+" Paginas: "+paginas+" Leído: "+leido);
    }
    void leer(){
        leido=true;
            System.out.println("has leido :"+titulo);
    }
    public static void main(String[] args) {
        Libro libro1=new Libro("Harry potter y la camara secreta","J.K Roalling",1270,false);
        Libro libro2=new Libro("Brillo mío","Caloncho",3470,false);
        Libro libro3=new Libro("Un verano más","Tom Hanks",847,false);
        System.out.println("=====Antes de leer=====");
        libro1.mostrarInfo();
        libro2.mostrarInfo();
        libro3.mostrarInfo();
        System.out.println("===LEYENDO ELPRIMER LIBRO===");
        libro1.leer();
        System.out.println("=====DESPUES DE LEER=====");
        libro1.mostrarInfo();
        libro2.mostrarInfo();
        libro3.mostrarInfo();
    }
}
