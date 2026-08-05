public class Menu {
    public static void main(String[] args) {
        //RESOLUCION CON CLASE ANONIMA
        Runnable run=new Runnable(){
            @Override
            public void imprimir() {
                System.out.println("Hola desde clase anonima");
            }
        };
        run.imprimir();
        //RESOLUCION CON CLASE ANONIMA

        //RESOLUCION CON LAMBDAS
        Runnable  r2= ()->{
            System.out.println("Hola desde lambda");
        };
        r2.imprimir();

        //RESOLUCION CON LAMBDAS
    }
}
