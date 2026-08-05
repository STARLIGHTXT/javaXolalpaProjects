package gestionInventario;

import java.util.Scanner;

public class PruebaTienda {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        Tienda miTienda= new Tienda();
        String nombreProducto=null;
        var precioProducto=0.0;
        var cantidadStock=0;
        int selector=0;
        do {
            System.out.println("""
                === TIENDA ===
                1. Agregar producto
                2. Mostrar todos los productos
                3. Buscar producto por nombre
                4. Vender producto
                5. Reponer stock
                6. Mostrar productos con stock bajo
                7. Salir""");
            System.out.println("Ingrese la opcion deseada:");
            selector=Integer.parseInt(entrada.nextLine());
            switch (selector){
                case 1->{
                    do {
                        System.out.println("=====AGREGAR PRODUCTO=====");
                        System.out.println("Ingresa el nombre del producto:");
                        nombreProducto = entrada.nextLine();
                    }while (nombreProducto.isEmpty());
                    do {
                        System.out.println("Ingresa el precio del producto:");
                        precioProducto = Double.parseDouble(entrada.nextLine());
                    }while (precioProducto<0.0);
                    do {
                        System.out.println("Ingresa el Stock del producto:");
                        cantidadStock = Integer.parseInt(entrada.nextLine());
                    }while (cantidadStock<0);
                    Producto nombre = new Producto(nombreProducto, precioProducto, cantidadStock);
                    miTienda.agregarProducto(nombre);
                    System.out.println("Producto agregado correctamente...");
                    break;
                }
                case 2->{
                        System.out.println("=====MOSTRAR TODOS LOS PRODUCTOS=====");
                        miTienda.mostrarTodos();
                    break;
                }
                case 3->{

                        System.out.println("=====BUSCAR PRODUCTO POR NOMBRE=====");
                        System.out.println("Ingresa el nombre del producto:");
                        nombreProducto=entrada.nextLine();
                        if ( miTienda.buscarProducto(nombreProducto)==null){
                            System.out.println("Producto no encontrado...");
                        }else {
                            System.out.println("Producto encontrado...");
                            System.out.println(miTienda.buscarProducto(nombreProducto));
                        }
                    break;
                }
                case 4->{
                        System.out.println("=====VENDER PRODUCTO=====");
                        do {
                            System.out.println("Ingresa el nombre del producto:");
                            nombreProducto=entrada.nextLine();
                        }while (nombreProducto.isEmpty());
                        do {
                            System.out.println("Ingresa la cantidad:");
                            cantidadStock=Integer.parseInt(entrada.nextLine());
                        }while (cantidadStock<0);
                    boolean ventaExitosa = miTienda.venderProducto(nombreProducto, cantidadStock);
                    if (ventaExitosa) {
                        System.out.println("¡Venta realizada con éxito!");
                    } else {
                        System.out.println("No se pudo realizar la operación (Stock insuficiente o producto inexistente)...");
                    }
                    break;
                }
                case 5->{

                        System.out.println("=====REPONER STOCK=====");
                        do {
                            System.out.println("Ingresa el nombre del producto:");
                            nombreProducto=entrada.nextLine();
                        }while (nombreProducto.isEmpty());
                        do {
                            System.out.println("Ingresa la cantidad:");
                            cantidadStock=Integer.parseInt(entrada.nextLine());
                        }while (cantidadStock<0);

                        miTienda.reponerProducto(nombreProducto,cantidadStock);
                    break;
                }
                case 6->{
                        System.out.println("=====MOSTRAR PRODUCTOS CON BAJO STOCK=====");
                        miTienda.mostrarStockBajo();
                    break;
                }
                case 7->{
                    System.out.println("Saliendo...");
                    break;
                }
                default -> {
                    System.out.println("Valor introducido fuera de rango...");
                }
            }
        }while (selector!=7);

    }
}
