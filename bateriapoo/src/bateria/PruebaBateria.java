package bateria;

public class PruebaBateria {
    public static void main(String[] args) {
    //Bateria con carga inicial de 30
        Bateria bateria1= new Bateria(30);
        bateria1.mostrar();
        System.out.println("=====USANDO DISPOSITIVO...=====");
        bateria1.usar(20);
        bateria1.mostrar();
        System.out.println("=====Enchufando dispositivo...=====");
        bateria1.enchufar();
        System.out.println("=====CARGAR BATERÍA=====");
        for (int i=0;i<40; i++){
            bateria1.cargar();
        }
        bateria1.mostrar();
        System.out.println("=====DESENCHUFANDO DISPOSITIVO=====");
        bateria1.desenchufar();
        System.out.println("=====USANDO POR 10 MINUTOS=====");
        bateria1.usar(10);
        System.out.println("=====ESTADO FINAL=====");
        bateria1.mostrar();
    }
}
