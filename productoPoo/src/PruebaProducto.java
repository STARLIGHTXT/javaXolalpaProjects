import java.util.Scanner;

public class PruebaProducto {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        String productoIngresado;
        var estado = true;
        Producto[] producto=new Producto[4];
        producto[0]=new Producto("Laptop",1000);
        producto[1]=new Producto("Mouse",25);
        producto[2]=new Producto("Teclado",45);
        producto[3]=new Producto("Monitor",300);
        System.out.println("Ingresa el nombre del producto a buscar:");
        productoIngresado=entrada.nextLine();
        for (int i=0;i< producto.length;i++){
            if (productoIngresado.equalsIgnoreCase(producto[i].getNombre())){
                producto[i].mostrarInfo();
                estado=true;
                break;
            }else {
                estado=false;
            }
        }
        if (!estado){
            System.out.println("Producto no encontrado");
        }
    }
}
