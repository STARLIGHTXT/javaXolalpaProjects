import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        Almacen<Productos>nuevoAlmacen=new Almacen<>();
        var estado=0;
        while (estado!=5){
            System.out.println("""
                    1.-Sgregar producto
                    2.-Buscar producto por codigo
                    3.-Eliminar producto por codigo
                    4.-Listar todos los productos
                    5.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (IllegalArgumentException e){
                System.out.println("argumento introducido invalido  "+e.getMessage());
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR PRODUCTO=====");
                        System.out.println("Ingresa el tipo de producto:");
                        String tipo= entrada.nextLine();
                        if (tipo.equalsIgnoreCase("alimenticio")){
                            System.out.println("Ingresa el codigo del producto:");
                            var codigo=entrada.nextLine();
                            System.out.println("Ingresa el nombre del producto:");
                            var nombre=entrada.nextLine();
                            System.out.println("Ingresa el precio:");
                            double precio=Double.parseDouble(entrada.nextLine());
                            System.out.println("Ingresa la fecha de caducidad:");
                            var caducidad=entrada.nextLine();
                            Alimenticio nuevoProdAlimenticio=new Alimenticio(codigo,nombre,precio,caducidad);
                            nuevoAlmacen.agregar(nuevoProdAlimenticio);
                        }else if (tipo.equalsIgnoreCase("electronico")){
                            System.out.println("Ingresa el codigo del producto:");
                            var codigo=entrada.nextLine();
                            System.out.println("Ingresa el nombre del producto:");
                            var nombre=entrada.nextLine();
                            System.out.println("Ingresa el precio:");
                            double precio=Double.parseDouble(entrada.nextLine());
                            System.out.println("Ingresa el numero de meses de garantia:");
                            var mesesGarantia=Integer.parseInt(entrada.nextLine());
                            Electronico nuevoElectronico=new Electronico(codigo,nombre,precio,mesesGarantia);
                            nuevoAlmacen.agregar(nuevoElectronico);
                        }else {
                            System.out.println("Tipo de prodcuto invalido");
                        }
                    }
                    case 2->{
                        System.out.println("=====BUSCAR PRODUCTO POR CODIGO=====");
                        System.out.println("Ingresa el codigo para buscar:");
                        var codigo=entrada.nextLine();
                        Productos producto=nuevoAlmacen.buscar(codigo);
                        if (producto!=null){
                            System.out.println("Producto encontrado: "+producto);//se manda a llamar el toString del producto encontrado
                        }else {
                            System.out.println("No enconmtrado...");
                        }
                    }
                    case 3->{
                        System.out.println("=====ELIMINAR PRODCUTO POR CODIGO=====");
                        System.out.println("Ingresa el codigo para eliminar:");
                        var codigo=entrada.nextLine();
                        boolean eliminado=nuevoAlmacen.eliminar(codigo);
                        if (eliminado){
                            System.out.println("Producto eliminado correctamente");
                        }else {
                            System.out.println("producto no eliminado");
                        }
                    }
                    case 4->{
                        System.out.println("=====LISTAR TODOS LOS PRODUCTOS=====");
                        nuevoAlmacen.listar();
                    }
                    case 5-> System.out.println("Salir");
                    default -> System.out.println("Argumento fuera de rango...");
                }
            }catch (NumberFormatException e){
                System.out.println("Argumento introducido en formato incorrecto  "+e.getMessage());
            }catch (IllegalArgumentException e){
                System.out.println("Error de autenticacion argumento invalido  "+e.getMessage());
            }

        }
    }
}
