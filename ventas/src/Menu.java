import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var estado = 0;
        ArrayList<Producto> productos = new ArrayList<>();
        ArrayList<Pedido> pedidos = new ArrayList<>();
        while (estado != 5) {
            System.out.println("""
                    1.-Agregar producto al inventario
                    2.-Moatrar inventario
                    3.-Crear pedido
                    4.-MostrarPedidos
                    5.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada:");
                estado = Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Formato ingresado no valido..." + e.getMessage());
                estado = 0;
                continue;
            }
            try {
                switch (estado) {
                    case 1 -> {
                        System.out.println("=====AGREGAR PRODUCTO AL INVENTARIO=====");
                        System.out.println("Ingresa el tipo de producto (FISICO O DIGITAL)");
                        var tipo = entrada.nextLine();
                        if (tipo.equalsIgnoreCase("FISICO")) {
                            System.out.println("Ingresa el nombre del producto:");
                            var nombre = entrada.nextLine();
                            System.out.println("Ingresa el precio:");
                            var precio=Double.parseDouble(entrada.nextLine());
                            System.out.println("Ingresa el stock:");
                            var stock=Integer.parseInt(entrada.nextLine());
                            System.out.println("Ingresa el peso:");
                            var peso=Double.parseDouble(entrada.nextLine());
                            ProductoFisico productoFisico=new ProductoFisico(nombre,precio,stock,peso);
                            boolean esAgregado=GestionPedidos.agregarProducto(productos,productoFisico);//upcasting
                            if (esAgregado){
                                System.out.println("Producto correctamente agregado");
                            }else {
                                System.out.println("Producto no agregado");
                            }
                        } else if (tipo.equalsIgnoreCase("DIGITAL")) {
                            System.out.println("Ingresa el nombre del producto:");
                            var nombre = entrada.nextLine();
                            System.out.println("Ingresa el precio:");
                            var precio=Double.parseDouble(entrada.nextLine());
                            System.out.println("Ingresa el stock:");
                            var stock=Integer.parseInt(entrada.nextLine());
                            System.out.println("Ingresa el enlace de descarga:");
                            var enlace=entrada.nextLine();
                            ProductoDigital productoDigital=new ProductoDigital(nombre,precio,stock,enlace);
                            boolean esAgregado=GestionPedidos.agregarProducto(productos,productoDigital);//upcasting
                            if (esAgregado){
                                System.out.println("Producto correctamente agregado");
                            }else {
                                System.out.println("Producto no agregado");
                            }
                        } else {
                            System.out.println("Opcion ingresada fuera de rango , intentalo otra vez...");
                        }
                    }
                    case 2 -> {
                        System.out.println("=====MOSTRAR INVENTARIO=====");
                        GestionPedidos.mostrarInventario(productos);
                    }
                    case 3 -> {
                        System.out.println("=====CREAR PEDIDO=====");
                        Pedido nuevoPedido=GestionPedidos.crearPedido(productos,entrada);
                        if (nuevoPedido!=null){
                            pedidos.add(nuevoPedido);
                            System.out.println("Pedido agregado correctamente");
                        }else {
                            System.out.println("El pedido no se ha agregado");
                        }
                    }
                    case 4 -> {
                        System.out.println("=====MOSTRAR PEDIDOS=====");
                        GestionPedidos.mostrarPedidos(pedidos);
                    }
                    case 5 -> System.out.println("Salir");
                    default -> System.out.println("Valor ingresado fuera de rango...");
                }
            } catch (NumberFormatException e) {
                System.out.println("Datos no validos..." + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error de autenticacion..." + e.getMessage());
            }
        }
    }
}
