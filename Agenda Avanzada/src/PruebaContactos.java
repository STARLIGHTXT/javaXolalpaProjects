import java.util.ArrayList;
import java.util.Scanner;

public class PruebaContactos {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        ArrayList<Contacto>lista=new ArrayList<>();
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar contacto
                    
                    2.-Mostrar todos los contactos
                    
                    3.-Buscar contacto por nombre
                    
                    4.-Modificar teléfono de un contacto
                    
                    5.-Eliminar contacto
                    
                    6.-Salir""");
            System.out.println("Ingresa La opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());
            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR CONTACTO=====");
                    System.out.println("Ingresa el nombre: ");
                    var nombre=entrada.nextLine();
                    System.out.println("Ingresa el telefono: ");
                    var telefono=entrada.nextLine();
                    System.out.println("Ingresa el Email: ");
                    var email=entrada.nextLine();
                    Contacto contacto=new Contacto(nombre,telefono,email);
                    GestionContactos.agregarContacto(lista,contacto);
                    break;
                }
                case 2->{
                    System.out.println("======MOSTRAR TODOS LOS CONTACTOS====");
                    GestionContactos.mostrarTodos(lista);
                    break;
                }
                case 3->{
                    System.out.println("======BUSCAR CONTACTO POR NOMBRE====");
                    System.out.println("Ingresa el nombre a buscar: ");
                    var nombre=entrada.nextLine();
                    Contacto cont =GestionContactos.buscarPorNombre(lista,nombre);
                    if (cont!=null){
                        System.out.println(cont);
                    }else {
                        System.out.println("Aun no hay contactos...");
                    }
                    break;
                }
                case 4->{
                    System.out.println("======MODIFICAR TELEFONO DE UN CONTACTO====");
                    System.out.println("Ingresa el nombre para buscar el telefono:");
                    var nombre=entrada.nextLine();
                    System.out.println("Ingresa el nuevo telefono:");
                    var nuevoTel=entrada.nextLine();
                    var modifTel=GestionContactos.modificarTelefono(lista,nombre,nuevoTel);
                    if (modifTel){
                        System.out.println("Telefono modificado correctamente...");
                    }else {
                        System.out.println("Telefono no modificado...");
                    }
                    break;
                }
                case 5->{
                    System.out.println("=====ELIMINAR CONTACTO=====");
                    System.out.println("Ingresa el nombre para eliminar :");
                    var nombre =entrada.nextLine();
                    var eliminar=GestionContactos.eliminarContacto(lista,nombre);
                    if (eliminar){
                        System.out.println("Contacto eliminado");
                    }else {
                        System.out.println("Contacto no eleiminado");
                    }
                    break;
                }
                case 6->{
                    System.out.println("======SALIR====");
                    break;
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango...");
                    break;
                }
            }
        }while (estado!=6);
    }
}
