import java.util.Scanner;

public class examenAntesdePoo {//12:40

    static void mostrarInventario(double[] precioProductos, String[] nombreProductos) {
        System.out.println("Aquí se muestra la informacion general de los productos ingresados");
        for (int i = 0; i < precioProductos.length; i++) {
            System.out.println("Nombre del producto: " + nombreProductos[i] + " Precio asignado: " + precioProductos[i]);
        }
    }

    static boolean buscarProducto(String producto, String[] nombreProductos) {
        boolean estado = false;
        for (int i = 0; i < nombreProductos.length; i++) {
            if (nombreProductos[i].equalsIgnoreCase(producto)) {
                estado = true;
                break;
            } else estado = false;
        }
        return estado;
    }

    static double[] aplicaDescuento(double descuento, double[] precios) {
        double[] nuevoArreglo = new double[precios.length];
        double presioNuevo = 0.0;
        for (int i = 0; i < precios.length; i++) {
            presioNuevo = descuento * precios[i];//0.2=0.2*12----precios=2.4
            double acum = precios[i] - presioNuevo;//acum=12-2.4
            nuevoArreglo[i] = acum;
        }
        return nuevoArreglo;
    }

    static void invertirArreglos(String[] nombres, double[] precios) {
        String ultimoNombre = "";
        double ultimoPrecio = 0.0;
        System.out.println("Arreglo de nombres antes de invertir:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i]);
        }
        ultimoNombre = nombres[nombres.length - 1];
        System.out.println("Arreglo de precios antes de invertir:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(precios[i]);
        }
        ultimoPrecio = precios[nombres.length - 1];
        //invertir nombres
        for (int i = nombres.length - 1; i > 0; i--) {
            nombres[i] = nombres[i - 1];
            precios[i] = precios[i - 1];
        }
        nombres[0] = ultimoNombre;
        precios[0] = ultimoPrecio;

        System.out.println("Impresion de arreglos recorridos hacia la derecha:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i] + "=====" + precios[i]);
        }
    }

    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var estado = 0;
        int cantidadProductos = 0;
        //declarar los arreglos como null para que sean globales en el main y se puedan usar en todas partes , ya despues se les
        //puede asignar valor solo llamando a la variable por su nombre  y asignandole valor con new tipoDato[]  (esto es importante porque nunca lo habia hecho)
        String[] nombreProductos = null;
        double[] preciosProductos = null;

        System.out.println("=====INVENTARIO DE PRODUCTOS=====");
        System.out.println("Elige la opcion deseada:");
        do {
            System.out.println("""
                        1. Agregar productos
                        2. Mostrar inventario
                        3. Buscar producto por nombre
                        4. Aplicar descuento a todos los productos
                        5. Rotar inventario (desplazar precios a la derecha)
                        6. Salir
                    """);
            estado = Integer.parseInt(entrada.nextLine());
            if (estado != 1 && estado != 2 && estado != 3 && estado != 4 && estado != 5 && estado != 6) {
                System.out.println("Numero fuera de rango intentalo denuevo...");
            }
            switch (estado) {//Aquí se ve el ejemplo del alcance de las variables , si defino los arreglos dentro de la estructura switsh , los valores de los arreglos no son accesibles
                //para los otros cases o alguna otra parte del codigo
                case 1 -> {
                    System.out.println("=====AGREGAR PRODUCTO=====");
                    System.out.println("Ingresa la cantidad de productos que deseas agregar:");
                    cantidadProductos = Integer.parseInt(entrada.nextLine());
                    nombreProductos = new String[cantidadProductos];
                    preciosProductos = new double[cantidadProductos];
                    if (cantidadProductos <= 0) {
                        System.out.println("Valor fuera de rango intentalo denuevo...");
                    }
                    do
                    {//si el valor es menor que cero te regresa al menu principal para que lo intentes nuevamente  y no asigna el valor a la funcion agregar productos
                        for (int i = 0; i < cantidadProductos; i++) {
                            System.out.println("Ingrese el nombre del producto " + (i + 1) + " :");
                            nombreProductos[i] = entrada.nextLine();
                            System.out.println("Ingresa el precio del producto " + (i + 1) + " :");
                            preciosProductos[i] = Double.parseDouble(entrada.nextLine());
                        }
                        System.out.println("Productos correctamente ingresados...");
                    } while (cantidadProductos > 0);
                    break;
                }
                case 2 -> {
                    System.out.println("=====MOSTRAR INVENTARIO=====");
                    if (nombreProductos != null && preciosProductos != null)
                        mostrarInventario(preciosProductos, nombreProductos);
                    else {
                        System.out.println("Error selecciona primero la opcion 1... ");
                    }
                    break;
                }
                case 3 -> {
                    System.out.println("=====BUSCAR PRODUCTO=====");
                    System.out.println("Ingresa el nombre del producto que deseas buscar:");
                    var nombreBuscar = entrada.nextLine();
                    if (nombreProductos != null) {
                        if (buscarProducto(nombreBuscar, nombreProductos) == true) {
                            System.out.println("El producto que buscas está en stock");
                        } else {
                            System.out.println("Producto no encontrado...");
                        }
                        break;
                    } else {
                        System.out.println("Error selecciona primero el numero 1...");
                    }
                    break;
                }
                case 4 -> {
                    System.out.println("=====APLICAR DESCUENTO A TODOS LOS PRODUCTOS=====");
                    double descuento = 0;
                    double descDecimal = 0.0;
                    System.out.println("Ingresa el descuento deseado:");
                    descuento = Integer.parseInt(entrada.nextLine());
                    descDecimal = descuento / 100;
                    if (preciosProductos != null) {
                        preciosProductos = aplicaDescuento(descDecimal, preciosProductos);
                    } else {
                        System.out.println("Error llena primero el numero 1...");
                    }
                    break;
                }
                case 5 -> {
                    System.out.println("=====ROTAR INVENTARIO=====");
                    if (nombreProductos != null && preciosProductos != null) {
                        invertirArreglos(nombreProductos, preciosProductos);
                    } else {
                        System.out.println("Error , llena primero el numero 1");
                    }
                    break;
                }
                case 6 -> {
                    System.out.println("=====SALIR...=====");
                    break;
                }
                default -> System.out.println("unreachable...");
            }
        } while (estado != 6);
    }
}