import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);
        System.out.println("Ingresa el id del producto:");
        int id=Integer.parseInt(entrada.nextLine());

        Optional<Productos>prodEncontrado=buscarProducto(id);
        if (prodEncontrado.isPresent()){
            Productos p=prodEncontrado.get();//quita el optional del objeto encontrado  esto se hace porque tambien puiede ser null
            System.out.println("Producto: "+p.getNombreProducto());
            Optional<Double>precioDesc=obtenerPrecioConDescuento(p);
            if (precioDesc.isPresent()){
                System.out.println("El precio con descuento es : "+precioDesc.get());
            }else {
                System.out.println("Sin descuento");
            }
        }else {
            System.out.println("Producto no encontrado");
        }
    }
    //metodos

    private static Optional<Productos> buscarProducto(int id) {
        return listaProductos().stream().filter(n->n.getIdproducto()==id).findFirst();
    }
    private static  Optional<Double> obtenerPrecioConDescuento(Productos p){
        return Optional.ofNullable(p.getPrecioDescuento());
    }

    private static List<Productos> listaProductos(){
        List<Productos>producto= Arrays.asList(
                new Productos("Laptop Gaming", 1200.0, 1050.0),
                new Productos("Smartphone 5G", 800.0, 720.0),
                new Productos("Audífonos Bluetooth", 150.0, 120.0),
                new Productos("Monitor 4K", 450.0, null),
                new Productos("Teclado Mecánico", 110.0, 89.99),
                new Productos("Mouse Inalámbrico", 50.0, 42.50),
                new Productos("Tablet 10 Pulgadas", 300.0, null),
                new Productos("Smartwatch", 220.0, 180.0),
                new Productos("Bocina Portátil", 90.0, 75.0),
                new Productos("Cámara Web HD", 70.0, null),
                new Productos("Disco Duro Externo 1TB", 85.0, 70.0),
                new Productos("Silla Gamer", 250.0, 210.0),
                new Productos("Micrófono USB", 130.0, 99.99),
                new Productos("Router Wi-Fi 6", 140.0, 115.0),
                new Productos("Cargador Carga Rápida", 35.0, 25.0)
        );
        return producto;
    }
}
