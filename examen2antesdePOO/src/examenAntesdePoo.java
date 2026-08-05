import java.util.Scanner;

public class examenAntesdePoo {
    //metodo de mostrar lista
    static void mostrarLista(String[] nombres, double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("El alumno " + (i + 1) + " es = " + nombres[i] + "--- Su nota final es: " + notas[i]);
        }
    }
    //METODOS PARA LA OPCION 3 =====VER ESTADISTICAS=====
    static double promedio(double[] notas) {
        double suma = 0;
        double promedio = 0.0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return promedio = suma / notas.length;
    }
    //Calculo de la calificacion maxima
    static int maximo(double[] notas) {
        int indice = 0;
        double minimoValor = Double.MIN_VALUE;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > minimoValor) {
                minimoValor = notas[i];
                indice = i;
            }
        }
        return indice;
    }
    static int minimo(double[] notas) {
        int indice = 0;
        double maximoValor = Double.MAX_VALUE;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < maximoValor) {
                maximoValor = notas[i];
                indice = i;
            }
        }
        return indice;
    }
    static int contarAprobados(double[] notas) {
        int contador = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > 6.0) {
                contador++;
            }
        }
        return contador;
    }
    //metodo para buscar un estudiante por su nombre
    static int buscar(String[] nombres, String nombre) {
        int indice = 0;
        for (int i = 0; i < nombres.length; i++) {
            if (nombre.equalsIgnoreCase(nombres[i])) {
                return i;
            }
        }
        return -1;
    }
    //BONIFICACION calcular cuantos puntos le faltan para el 10 a cada estudiante  y actualizar las calificaciones
    static double[] bonificar(double[] notas) {
        //se crea un arreglo nuevo para la cantidad de puntos que le falta a cada estudiante para alcanzar el 10
        //hay que sumar los valores del arreglo de las calificaciones normales mas el de los puntos extra
        double puntosExtra = 0.0;
        double[] almacenarPuntosExtra = new double[notas.length];
        for (int i = 0; i < notas.length; i++) {
            almacenarPuntosExtra[i] = 10 - notas[i];
        }
        return almacenarPuntosExtra;
    }
    static void ordenaNotas(String[] nombres, double[] notas) {
        //Repetir el ciclo por cada elemento del arreglo
        int n = notas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                // Usamos '<' porque tu consigna pide ordenar de MAYOR a MENOR
                if (notas[j] < notas[j + 1]) {

                    // 1. Intercambio de notas (Vaso auxiliar double)
                    double auxNota = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = auxNota;

                    // 2. Intercambio de nombres en la misma posición (Vaso auxiliar String)
                    String auxNombre = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxNombre;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int indiceEnMain = 0;
        int indice2Enmain = 0;
        int disparador = 0;
        int numEstudiantes = 0;
        String nombrePropio = "";
        String[] nombreEstudiantes = null;
        double[] calificacionesEstudiantes = null;
        while (disparador != 7) {
            System.out.println("""
                      1. Registrar estudiantes y notas
                      2. Mostrar lista de estudiantes y notas
                      3. Ver estadísticas (promedio, máximo, mínimo, aprobados)
                      4. Buscar estudiante por nombre (mostrar su nota)
                      5. Aplicar bonificación (sumar puntos extra a todos, sin superar 10)
                      6. Ordenar estudiantes por nota (de mayor a menor) – SIN usar Arrays.sort
                      7. Salir
                    """);
            System.out.println("Ingresa la opcion deseada:");
            disparador = Integer.parseInt(entrada.nextLine());
            switch (disparador) {
                case 1 -> {
                    System.out.println("=====REGISTRAR ESTUDIANTES=====");
                    do {
                        System.out.println("Ingresa la cantidad de estudiantes a registrar(2-10):");
                        numEstudiantes = Integer.parseInt(entrada.nextLine());
                    } while (numEstudiantes < 2 || numEstudiantes > 10);//validacion para ingrersar el numero de estudiantes dentro del rango
                    calificacionesEstudiantes = new double[numEstudiantes];
                    nombreEstudiantes = new String[numEstudiantes];
                    System.out.println("Ingresa los datos de los estudiantes:");
                    for (int i = 0; i < numEstudiantes; i++) {
                        System.out.println("Ingresa el nombre del estudiante " + (i + 1) + " :");
                        nombreEstudiantes[i] = entrada.nextLine();
                        do {
                            System.out.println("Ingresa la calificacion del estudiante " + (i + 1) + " :");
                            calificacionesEstudiantes[i] = Double.parseDouble(entrada.nextLine());
                        } while (calificacionesEstudiantes[i] < 0.0 || calificacionesEstudiantes[i] > 10.0);
                    }
                }
                case 2 -> {
                    if (calificacionesEstudiantes == null && nombreEstudiantes == null) {
                        System.out.println("Error llena primero la opcion 1...");
                    }
                    while (calificacionesEstudiantes != null && nombreEstudiantes != null) {
                        System.out.println("=====MOSTRAR LISTA DE ALUMNOS Y CALIFICACIONES=====");
                        mostrarLista(nombreEstudiantes, calificacionesEstudiantes);
                        break;
                    }
                }
                case 3 -> {
                    if (calificacionesEstudiantes == null && nombreEstudiantes == null) {
                        System.out.println("Error llena primero la opcion 1...");
                    }
                    while (calificacionesEstudiantes != null && nombreEstudiantes != null) {
                        indiceEnMain = maximo(calificacionesEstudiantes);
                        indice2Enmain = minimo(calificacionesEstudiantes);
                        System.out.println("=====ESTADISTICAS=====");
                        System.out.println("Promedio general:" + promedio(calificacionesEstudiantes));
                        System.out.println("Maxima calificacion:  " + calificacionesEstudiantes[indiceEnMain] + "  Nombre del estudiante:  " + nombreEstudiantes[indiceEnMain]);
                        System.out.println("Minima calificacion:  " + calificacionesEstudiantes[indice2Enmain] + "  Nombre del estudiante:  " + nombreEstudiantes[indice2Enmain]);
                        System.out.println("Cantidad de aprobados: " + contarAprobados(calificacionesEstudiantes));
                        break;
                    }
                }
                case 4 -> {
                    if (calificacionesEstudiantes == null && nombreEstudiantes == null) {
                        System.out.println("Error llena primero la opcion 1...");
                    }
                    while (calificacionesEstudiantes != null && nombreEstudiantes != null) {
                        System.out.println("=====BUSCAR ESTUDIANTE POR NOMBRE=====");
                        System.out.println("Ingresa el nombre del estudiante:");
                        nombrePropio = entrada.nextLine();
                        int indiceEnMainBusqueda = buscar(nombreEstudiantes, nombrePropio);
                        if (indiceEnMainBusqueda != -1) {
                            System.out.println("Usuario encontrado :" + nombreEstudiantes[indiceEnMainBusqueda] + " Nota: " + calificacionesEstudiantes[indiceEnMainBusqueda]);
                        } else {
                            System.out.println("Estudiante no encontrado");
                        }
                        break;
                    }
                }
                case 5 -> {
                    if (calificacionesEstudiantes == null && nombreEstudiantes == null) {
                        System.out.println("Error llena primero la opcion 1...");
                    }
                    while (calificacionesEstudiantes != null && nombreEstudiantes != null) {
                        double[] califFinal = bonificar(calificacionesEstudiantes);
                        System.out.println("=====BONIFICACION GENERAL=====");
                        for (int i = 0; i < califFinal.length; i++) {
                            System.out.println("El alumno " + nombreEstudiantes[i] + " tiene una calificacion de: " + calificacionesEstudiantes[i] + " y obtuvo " + califFinal[i] + " de bonificacion.");
                            calificacionesEstudiantes[i] += califFinal[i];
                        }
                        System.out.println("Las calificaciones se han actualizado...");
                        break;
                    }
                }
                case 6 -> {
                    if (calificacionesEstudiantes == null && nombreEstudiantes == null) {
                        System.out.println("Error llena primero la opcion 1...");
                    }
                    while (calificacionesEstudiantes != null && nombreEstudiantes != null){
                        //contega el valor retornado para no consumir tanto tiempo de procesamiento de la memoria
                        //ordenar alumnos por nota en el array calificacionEstudiantes
                        System.out.println("=====ORDEN DE FORMA ASCENDENTE DE LAS CALIFICACIONES INGRESADAS=====");
                        ordenaNotas(nombreEstudiantes,calificacionesEstudiantes);
                        System.out.println("=====Lista de alumnos ordenada=====");
                        mostrarLista(nombreEstudiantes,calificacionesEstudiantes);
                        break;
                    }
                }
                case 7 -> {
                    System.out.println("SALIENDO...");
                    break;
                }
                default -> System.out.println("Valor fuera de rango...");
            }
        }
    }
}
