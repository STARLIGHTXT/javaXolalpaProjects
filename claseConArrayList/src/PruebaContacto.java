import java.util.ArrayList;
import java.util.Scanner;

public class PruebaContacto{
    public static void main(String[] args) {
        var nombreBuscar="";
        var estado=false;
        Scanner entrada = new Scanner(System.in);
        ArrayList<Contacto> agenda=new ArrayList<>();
        agenda.add(new Contacto("Carlos","5619376487"));
        agenda.add(new Contacto("Daniela","5689468946"));
        agenda.add(new Contacto("Juan","5529674920"));
        for (Contacto contact: agenda){
            contact.mostrarInfo();
        }
        System.out.println("Ingresa un nombre que desees buscar:");
        nombreBuscar= entrada.nextLine();
        for (Contacto contact:agenda){
            if (contact.getNombre().equalsIgnoreCase(nombreBuscar)){
                estado=true;
                System.out.println(contact.getTelefono());
                break;
            }
        }
        if (!estado){
            System.out.println("Contacto no encontrado");
        }
        System.out.println("Ingresa un nombre para eliminar:");
        nombreBuscar=entrada.nextLine();
        for (int i=0;i<agenda.size();i++){
            if (agenda.get(i).getNombre().equalsIgnoreCase(nombreBuscar)){
                agenda.remove(i);
                System.out.println("Contacto eliminado correctamente");
                estado=true;
                break;
            }
        }
        if (!estado){//si estado permanece en false
            System.out.println("Contacto no encontrado");
        }
        for (int i=0;i< agenda.size();i++){
            agenda.get(i).mostrarInfo();
        }
    }
}
