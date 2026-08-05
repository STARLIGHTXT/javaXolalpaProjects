public class Menu {
    public static void main(String[] args) {
        Numero<Integer> n=new Numero<>(11);
        System.out.println(n.obtenerValor());
        Numero<Double>n1=new Numero<>(3.1416);
        System.out.println(n1.obtenerValor());
    }
}
