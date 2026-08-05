import java.util.Scanner;

public class PruebaProducto {
    public static void main(String[] args) {
        Producto[] arreglo=new Producto[4];
        var estado=false;
        arreglo[0]=new Producto("Papel de baño",45);
        arreglo[1]=new Producto("dona de chocolate",17);
        arreglo[2]=new Producto("oso de peluche",125);
        arreglo[3]=new Producto("caja de cerillos",12);
        var entrada = new Scanner(System.in);

        System.out.println("Ingresa el nombre del producto a buscar:");
        var nombre=entrada.nextLine();
        for (int i=0;i< arreglo.length;i++){
            if (arreglo[i].getNombre().equalsIgnoreCase(nombre)){
                arreglo[i].mostrarPrecio();
                estado=true;
                break;
            }
        }
        if (!estado){
            System.out.println("Producto no encontrado...");
        }
    }
}
