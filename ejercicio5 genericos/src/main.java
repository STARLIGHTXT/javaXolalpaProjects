public class main {
    public static void main(String[] args) {
        ProcesadorString nuevoProcesador=new ProcesadorString();
        System.out.println(nuevoProcesador.procesar("Hola Mundo"));
        ProcesadorNumero nuevoProcesadorNumero=new ProcesadorNumero();
        System.out.println(nuevoProcesadorNumero.procesar(10));
    }
}
