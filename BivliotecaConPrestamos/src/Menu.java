import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ArrayList<Material>lista=new ArrayList<>();
        Scanner entrada = new Scanner(System.in);
        var estado=0;
        while (estado!=7){
            System.out.println("""
                    1.-Agregar libro
                    2.-Agregar revista
                    3.-Mostrar todos los materiales
                    4.-Buscar Material por Titulo
                    5.-Presatar Material
                    6.-Devolver Material
                    7.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Formato ingresado incorrecto..."+e.getMessage());
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR LIBRO=====");
                        System.out.println("Ingresa el titulo:");
                        var titulo=entrada.nextLine();
                        System.out.println("Ingresa el año:");
                        var anio=Integer.parseInt(entrada.nextLine());
                        System.out.println("Ingresa el nombre del autor:");
                        var autor=entrada.nextLine();
                        Libro libro=new Libro(titulo,anio,autor);
                        boolean nuevoLibro=Gestion.agregarMaterial(lista,libro);
                        if (nuevoLibro){
                            System.out.println("Libro agregado correctamente");
                        }else {
                            System.out.println("Libro no agregado");
                        }
                    }
                    case 2->{
                        System.out.println("=====AGREGAR REVISTA=====");
                        System.out.println("Ingresa el titulo:");
                        var titulo=entrada.nextLine();
                        System.out.println("Ingresa el año:");
                        var anio=Integer.parseInt(entrada.nextLine());
                        System.out.println("Ingresa el numerom de edicion:");
                        var numeroEdicion=Integer.parseInt(entrada.nextLine());
                        Revista revista=new Revista(titulo,anio,numeroEdicion);
                        boolean nuevaRevista=Gestion.agregarMaterial(lista,revista);
                        if (nuevaRevista){
                            System.out.println("Revista agregada correctamente");
                        }else {
                            System.out.println("Revista no agregada");
                        }
                    }
                    case 3->{
                        System.out.println("=====MOSTRAR TODOS LOS MATERIALES=====");
                        Gestion.mostrarTodos(lista);
                    }
                    case 4->{
                        System.out.println("=====BUSCAR MATERIAL POR TITULO=====");
                        System.out.println("Ingresa el titulo:");
                        var titulo=entrada.nextLine();
                        Material materialBuscado=Gestion.buscarMaterialPorTitulo(lista,titulo);
                        if (materialBuscado==null){
                            System.out.println("No encontrado");
                        }else {
                            System.out.println("Titulo:"+materialBuscado.getTitulo()+" Ha sido encontrado...");
                        }
                    }
                    case 5->{
                        System.out.println("=====PRESTAR MATERIAL=====");
                        System.out.println("Ingresa el titulo:");
                        var titulo=entrada.nextLine();
                        boolean prestado=Gestion.prestarMaterial(lista,titulo);
                        if (prestado){
                            System.out.println("Se ha prestado el libro");
                        }else {
                            System.out.println("No ha sido posible prestar el material");
                        }
                    }
                    case 6->{
                        System.out.println("=====DEVOLVER MATERIAL=====");
                        System.out.println("Ingresa el nombre del material:");
                        var nombre=entrada.nextLine();
                        boolean devolver=Gestion.devolverMaterial(lista,nombre);
                        if (devolver){
                            System.out.println("Material devuelto de forma correcta");
                        }else {
                            System.out.println("No se ha podido devolver el material");
                        }
                    }
                    case 7->{
                        System.out.println("Salir...");
                    }
                    default -> System.out.println("Valor fuera de rango...");
                }
            }catch (NumberFormatException e){
                System.out.println("Formato ingresado no valido..."+e.getMessage());
                estado=0;
            }catch (IllegalArgumentException e){
                System.out.println("Error de validacion..."+e.getMessage());
                estado=0;
            }
        }
    }
}
