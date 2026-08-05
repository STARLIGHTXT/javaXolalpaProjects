import java.util.IllegalFormatCodePointException;
import java.util.Scanner;

public class ExamenFinalAntesDePOO {
    static void mostrarLista(String[] nombresCanciones, int[] duracionCanciones) {
        System.out.println("Lista de canciones actualizada:");
        for (int i = 0; i < nombresCanciones.length; i++) {
            System.out.println("NOMBRE: " + nombresCanciones[i] + " DURACION: " + duracionCanciones[i]);
        }
    }
    static void ordenaCancionesPorDuracion(String[] nombresCanciones, int[] duracionCanciones) {
        //ordenamiento de duraciones
        for (int i = 0; i < duracionCanciones.length - 1; i++) {
            for (int j = 0; j < duracionCanciones.length - 1; j++) {
                if (duracionCanciones[j] > duracionCanciones[j + 1]) {
                    int aux = duracionCanciones[j];
                    duracionCanciones[j] = duracionCanciones[j + 1];
                    duracionCanciones[j + 1] = aux;
                    //Estoy repitiendo las operaciones para los nombres como un espejo
                    String auxNombres = nombresCanciones[j];
                    nombresCanciones[j] = nombresCanciones[j + 1];
                    nombresCanciones[j + 1] = auxNombres;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombresCanciones = null;
        int[] duracionCanciones = null;
        int numCanciones = 0;
        int disparador = 0;
        do {
            System.out.println("""
                    === SISTEMA DE CANCIONES ===
                    1. Agregar canciones
                    2. Mostrar lista original
                    3. Ordenar por duración (menor a mayor)
                    4. Mostrar lista ordenada
                    5. Salir""");
            System.out.println("Ingresa la opcion deseada:");
            disparador = Integer.parseInt(entrada.nextLine());
            switch (disparador) {
                case 1 -> {
                    do {
                        System.out.println("Ingresa el numero de caciones a regisatrar(2-10):");
                        numCanciones = Integer.parseInt(entrada.nextLine());
                        //asiganandole el tamaño segun el numero de canciones
                        nombresCanciones = new String[numCanciones];
                        duracionCanciones = new int[numCanciones];
                    } while (numCanciones < 2 || numCanciones > 10);
                    System.out.println("Ingresa los datos de las canciones:");
                    for (int i = 0; i < numCanciones; i++) {
                        System.out.println("Ingresa el nombre de la cancion " + (i + 1) + " :");
                        nombresCanciones[i] = entrada.nextLine();
                        do {
                            System.out.println("Ingresa la duracio de la cancion " + (i + 1) + " en segundos (>0 y <=600):");
                            duracionCanciones[i] = Integer.parseInt(entrada.nextLine());
                        } while (duracionCanciones[i] <= 0 || duracionCanciones[i] > 600);
                    }
                    break;
                }
                case 2 -> {
                    if (duracionCanciones != null && nombresCanciones != null) {
                        mostrarLista(nombresCanciones, duracionCanciones);
                    } else {
                        System.out.println("Error , llena primero la opcion 1 ...");
                    }
                    break;
                }
                case 3 -> {
                    System.out.println("=====ORDENAR CANCIONES POR DURACION=====");
                    if (duracionCanciones != null && nombresCanciones != null) {
                        ordenaCancionesPorDuracion(nombresCanciones, duracionCanciones);
                        System.out.println("Lista ordenada correctamente...");
                    } else {
                        System.out.println("Error , llena primero la opcion 1...");
                    }
                    break;
                }
                case 4 -> {
                    if (duracionCanciones != null && nombresCanciones != null) {
                        System.out.println("=====MUESTRA LA LISTA ORDENADA=====");
                        mostrarLista(nombresCanciones, duracionCanciones);
                    } else {
                        System.out.println("Error , llena primero la opcion 1...");
                    }
                    break;
                }
                case 5 -> {
                    System.out.println("SALIR...");
                    break;
                }
                default -> {
                    System.out.println("Valor ingresado fuera de rango...");
                    break;
                }
            }
        } while (disparador != 5);
    }
}
