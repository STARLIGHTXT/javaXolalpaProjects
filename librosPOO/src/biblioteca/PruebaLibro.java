package biblioteca;

public class PruebaLibro {
    public static void main(String[] args) {
        Libro libro1=new Libro("El caliz de fuego","J.K Roalling",1750);
        Libro libro2=new Libro("El fantasma de Kanterville","Arthur Donald Coille",4000);
        System.out.println(libro1.toString());
        System.out.println(libro2.toString());
        //modificando valores
        libro1.setTitulo("Hola mundo");
        System.out.println(libro1.toString());
        libro2.setNumeroPaginas(10000);
        System.out.println(libro2.toString());
    }
}
