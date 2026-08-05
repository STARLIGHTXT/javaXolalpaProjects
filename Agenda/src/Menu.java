import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ArrayList<Contacto>lista = new ArrayList<>();
        Scanner entrada=new Scanner(System.in);
        var estado=0;
        while (estado!=4){
            System.out.println("""
                    1.-Agregar contacto
                    2.-Mostrar todos
                    3.-Buscar por nombre
                    4.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error al ingresar formato incorrecto: "+e.getMessage());
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR CONTACTO=====");
                        System.out.println("Ingresa el nombre:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el numero:");
                        var numero=entrada.nextLine();
                        System.out.println("Ingresa el E-mail:");
                        var email=entrada.nextLine();
                        Contacto contacto=new Contacto(nombre,numero,email);
                        boolean contactoAgregado=GestionContactos.agregarContacto(lista,contacto);
                        if (contactoAgregado){
                            System.out.println("El contacto fue agregado correctamente");
                        }else {
                            System.out.println("El contacto no se pudo agregar...");
                        }
                    }
                    case 2->{
                        System.out.println("=====MOSTRAR TODOS=====");
                        GestionContactos.mostrarTodos(lista);
                    }
                    case 3->{
                        System.out.println("=====BUSCAR POR NOMBRE=====");
                        System.out.println("Ingresa el nombre:");
                        var nombre= entrada.nextLine();
                        Contacto contactoBuscado=GestionContactos.buscarPorNombre(lista,nombre);
                        if (contactoBuscado!=null){
                            System.out.println("Nombre: "+contactoBuscado.getNombre()+" | Telefono: "+contactoBuscado.getTelefono()+" | E-Mail: "+contactoBuscado.getEmail());
                        }else {
                            System.out.println("Contacto no encontrado");
                        }
                    }
                    case 4->{
                        System.out.println("Salir...");
                    }
                    default -> System.out.println("Valor introducido fuera de rango...");
                }
            }catch (NumberFormatException e){
                System.out.println("Error al ingresar formato incorrecto: "+e.getMessage());
                estado=0;
            }catch (IllegalArgumentException e){
                System.out.println("Error de autenticacion: "+e.getMessage());
                estado=0;
            }
        }
    }

}
