public class Menu {
    public static void main(String[] args) {
        Par<Integer,Double>p1=new Par<>(24,12.3);
        System.out.println(p1);
        //experimento llamando al objeto de la clase dentro de los parametros der otro objeto
        Par<String,Par<Integer,Double>>p2=new Par<>("Este es un par",p1);
        System.out.println(p2);
        Par<String,Integer>p3=new Par<>("Cervezas",45);
        System.out.println(p3);
    }
}
