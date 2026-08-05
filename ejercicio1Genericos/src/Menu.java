public class Menu {
    public static void main(String[] args) {
        Caja<Integer>c=new Caja<>(50);
        System.out.println(c);
        Caja<String>c1=new Caja<>("cervezas");
        System.out.println(c1);
        Caja<Double>c2=new Caja<>(3.1416);
        System.out.println(c2);
    }
}
