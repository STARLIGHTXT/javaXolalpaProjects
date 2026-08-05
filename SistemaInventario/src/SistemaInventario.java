import java.util.Scanner;

public class SistemaInventario {
    public static void main(String[] args) {
        //declaracion de variables
        var estado=false;
        int opcion=0;
        var productoNombre="";
        var entrada=new Scanner(System.in);
        //Delcaracion de vectores
        String[] categorias={"Electronica","Ropa","Alimentos"};
        String[][] productos={
                {"Laptop","Teléfono","Tablet","Audifonos"},
                {"Camisa","Pantalón","Zapatos","Chamarra"},
                {"Manzana","Pan","Leche","Queso"}
        };
        double[][] precios={
                {1500.0,8000.0,5000.0,1200.0},
                {350.0,600.0,1200.0,800.0},
                {25.0,30.0,28.0,90.0}
        };
        int[][] stock={
                {5,10,3,8},
                {12,7,4,6},
                {20,15,10,5}
        };
        String[] nombres=new String[3];

        do{
            System.out.println("""
                    === SISTEMA DE INVENTARIO ===
                    1.- Ver inventario completo:
                    2.- Buscar producto por nombre:
                    3.- Actualizar stock:
                    4.- Agregar nuevo producto:
                    5.- Realizar venta:
                    6.- Salir...
                    Elige una opción:
                    """);
            opcion=Integer.parseInt(entrada.nextLine());
            switch (opcion){
                case 1->{
                    System.out.println("Inventario completo:");
                    System.out.println("Categoría: "+categorias[0]);
                    System.out.println("------------------------------------");
                    System.out.println("***Producto     Precio     Stock***");
                    System.out.println("------------------------------------");
                    for (int i=0;i<4;i++){
                        System.out.println(productos[0][i]+"     || "+precios[0][i]+"    ||   "+stock[0][i]);
                    }
                    System.out.println("Categoría: "+categorias[1]);
                    System.out.println("------------------------------------");
                    System.out.println("***Producto     Precio     Stock***");
                    System.out.println("------------------------------------");
                    for (int i=0;i<4;i++){
                        System.out.println(productos[1][i]+"     || "+precios[1][i]+"    ||   "+stock[1][i]);
                    }
                    System.out.println("Categoría: "+categorias[2]);
                    System.out.println("------------------------------------");
                    System.out.println("***Producto     Precio     Stock***");
                    System.out.println("------------------------------------");
                    for (int i=0;i<4;i++){
                        System.out.println(productos[2][i]+"     || "+precios[2][i]+"    ||   "+stock[2][i]);
                    }
                    break;
                }
                case 2->{
                    System.out.println("Busqieda de producto por nombre:");
                    System.out.println("Ingresa el nombre del producto:");
                    productoNombre=entrada.nextLine();
                    for (int i=0;i<productos.length;i++){
                        for (int j=0;j<productos.length;j++){
                            if (productoNombre.equalsIgnoreCase(productos[i][j])){
                                System.out.println("Producto encontrado:"+productos[i][j]+"En la posicion: ["+i+"]["+j+"] :");
                                System.out.println("Stock disponible:"+stock[i][j]);
                                System.out.printf("Precio :$ %.2f ",precios[i][j]);
                                System.out.println();
                                estado=true;
                                break;
                            }
                        }
                    }
                    if (estado){
                        System.out.println("encontrado...");
                    }else
                    if (estado!=true){
                        System.out.println("Producto no encontrado...");
                    }
                    break;
                }
                case 3->{
                    System.out.println("Actualizar stock:");

                    break;
                }
                case 4->{
                    System.out.println("Agregar nuevo producto:");
                    break;
                }
                case 5->{
                    System.out.println("Realizar venta:");
                    break;
                }
                case 6->{
                    System.out.println("Saliendo...");
                    break;
                }
                default -> System.out.println("Introduce un valor dentro del rango...");

            }

        }while(opcion!=6);

    }
}
