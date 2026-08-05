import java.util.ArrayList;

public class PruebaVehiculos {
    public static void main(String[] args) {
        ArrayList<Coche> coche=new ArrayList<>();
        coche.add(new Coche("Ford",250,4));
        coche.add(new Coche("Mustang",150,2));
        coche.add(new Coche("Ranger",-10,6));
        coche.add(new Coche("Aveo",250,-1));
        for (Coche cochecito:coche){
            cochecito.mostrarInfo();
        }
    }
}
