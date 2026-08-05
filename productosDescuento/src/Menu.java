import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ArrayList<Producto>lista=new ArrayList<>();
        Scanner entrada = new Scanner(System.in);
        var estado=0;
        while (estado!=5){
            System.out.println("""
                    1.-Agregar producto alimenticio
                    2.-Agregar producto electrónico
                    3.-Mostrar Todos
                    4.-AplicarDescuento a un producto
                    5.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado=Integer.parseInt(entrada.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Formato introducido no permitido "+e.getMessage());
                estado=0;
                continue;
            }
            try {
                switch (estado){
                    case 1->{
                        System.out.println("=====AGREGAR PRODUCTO ALIMENTICIO=====");
                        System.out.println("Ingresa el nombre del producto:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el precio:");
                        var precio=Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa el stock:");
                        var stock=Integer.parseInt(entrada.nextLine());
                        ProductoAlimenticio productoAlimenticio=new ProductoAlimenticio(nombre,precio,stock);
                        boolean agregarProducto=GestionProductos.agregarProductos(lista,productoAlimenticio);
                        if (agregarProducto){
                            System.out.println("Producto agregado correctamente...");
                        }else {
                            System.out.println("No fue posible agregar el producto...");
                        }
                    }
                    case 2->{
                        System.out.println("=====AGREGAR PRODUCTO ELECTRONICO=====");
                        System.out.println("Ingresa el nombre del producto:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el precio:");
                        var precio=Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa el stock:");
                        var stock=Integer.parseInt(entrada.nextLine());
                        ProductoElectronico productoElectronico=new ProductoElectronico(nombre,precio,stock);
                        boolean agregarProducto=GestionProductos.agregarProductos(lista,productoElectronico);
                        if (agregarProducto){
                            System.out.println("Producto agregado correctamente...");
                        }else {
                            System.out.println("No fue posible agregar el producto...");
                        }
                    }
                    case 3->{
                        System.out.println("=====MOSTRAR TODOS LOS PRODUCTOS=====");
                        GestionProductos.mostrarTodos(lista);
                    }
                    case 4->{
                        System.out.println("=====APLICAR DESCUENTO A UN PRODUCTO=====");
                        System.out.println("Ingresa el nombre del producto:");
                        var nombre=entrada.nextLine();
                        System.out.println("Ingresa el porcentaje de descuento:");
                        var descuento=Integer.parseInt(entrada.nextLine());
                        GestionProductos.aplicarDescuentoPorNombre(lista,nombre,descuento);
                    }
                    case 5->{
                        System.out.println("Sliendo...");
                    }
                    default -> System.out.println("Valor ingresado fuera de rango...");
                }
            }catch (NumberFormatException e){
                System.out.println("Error al intentar introducir un formato no compatible:"+e.getMessage());
                estado=0;
            }catch (IllegalArgumentException e){
                System.out.println("Error de validación..."+e.getMessage());
                estado=0;
            }
        }
    }
}
