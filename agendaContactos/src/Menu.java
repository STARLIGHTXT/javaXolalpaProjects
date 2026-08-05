import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        //ArrayList<Contacto>contactos=new ArrayList<>();
        Scanner entrada= new Scanner(System.in);
        GestionContactos nuevaGestion=new GestionContactos();
        int estado=0;
        while (estado!=5){
            System.out.println("""
                    1.-Agregar contacto personal
                    
                    2.-Agregar contacto empresarial
                    
                    3.-Mostrar todos los contactos
                    
                    4.-Buscar por nombre
                    
                    5.-Salir""");
            try{
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (IllegalArgumentException e){
                System.out.println("Error al ingresar el formato..."+e.getMessage());
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR CONTACTO PERSONAL=====");
                        System.out.println("Ingresa el nombre del contacto");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el telefono:");
                        var telefono=entrada.nextLine();
                        System.out.println("Ingresa el email:");
                        var email=entrada.nextLine();
                        Contacto contactoPersonal=new Contacto(nombre,telefono,email);

                        boolean nuevoContacto=nuevaGestion.agregarContacto(contactoPersonal);
                        if (nuevoContacto){
                            System.out.println("Contacto agregado correctamente...");
                        }else {
                            System.out.println("Contacto no agregafdo");
                        }
                    }
                    case 2->{
                        System.out.println("=====AGREGAR CONTACTO EMPRESARIAL=====");
                        System.out.println("Ingresa el nombre del contacto");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el telefono:");
                        var telefono=entrada.nextLine();
                        System.out.println("Ingresa el email:");
                        var email=entrada.nextLine();
                        System.out.println("Ingresa el nombre de la empresa");
                        var nombreEmpresa=entrada.nextLine();
                        ContactoEmpresarial nuevoContacto=new ContactoEmpresarial(nombre,telefono,email,nombreEmpresa);
                        boolean estaAgregado=nuevaGestion.agregarContacto(nuevoContacto);
                        if (estaAgregado){
                            System.out.println("Contacto agregado");
                        }else {
                            System.out.println("No agregado");
                        }
                    }
                    case 3->{
                        System.out.println("=====MOSTRAR TODOS LOS CONTACTOS=====");
                        nuevaGestion.mostrarTodos();
                    }
                    case 4->{
                        System.out.println("=====BUSCAR CONTACTO POR NOMBRE=====");
                        System.out.println("Ingresa el nombre del contacto:");
                        var nombre=entrada.nextLine();
                        Contacto busquedaContacto=nuevaGestion.buscarPorNombre(nombre);
                        if (busquedaContacto!=null){
                            System.out.println(busquedaContacto);
                        }else System.out.println("Contacto no encontrado...");
                    }
                    case 5->System.out.println("Salir");
                    default -> System.out.println("Valor ingresado fuera de rango...");
                }
            }catch (NumberFormatException e){
                System.out.println("Error al ingresar tipo de formato..."+e.getMessage());
            }catch (IllegalArgumentException e){
                System.out.println("Error de autenticacion..."+e.getMessage());
            }
        }
    }
}
