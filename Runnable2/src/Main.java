public class Main {
    public static void main(String[] args) {
        //clasea anonima
        Runnable saludo=new Runnable() {
            @Override
            public void run() {
                System.out.println("Hola desde la clase anonima");
            }
        };
        saludo.run();
        Runnable saludoLambda=()-> {
            System.out.println("Hola desde lambda");
        };
        saludoLambda.run();
    }
}
