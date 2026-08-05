import java.util.Scanner;

public class GestionCalificaciones {
    public static void main(String[] args) {
        //solicitar al usuario el numero de estudiantes
        //pedir nombre , 3 calificaciones del 0 al 10 y almacenar
        //la informacion en arreglos paralelos
        //calcular el promedio de cada estudiante y el promedio general
        //determinar si el alumno esta aprobado o reprobado
        //mostrar al final :
        //Lista completa de estudiantes con *nombre,sus 3 calificaciones,
        //promedio individuala, estado(aprobado o reprobado), promedio general del grupo
        //porcentaje de aprobados (manejar entradas validas)

        var entrada = new Scanner(System.in);
        var numeroEstudiantes = 0;

        //Solicitar numero de estudiantes
        System.out.println("Ingrese el número de estudiantes:");
        numeroEstudiantes = Integer.parseInt(entrada.nextLine());
        //creacion de arreglos
        //ciclo for para poner nombre a cada estudiante
        String[] nombreEstudiantes = new String[numeroEstudiantes];
        //ciclo for para poner calificacion a cada estudiante
        Double[][] calificaciones = new Double[numeroEstudiantes][3];
        //arreglo para guardar promedios
        Double[] promedios = new Double[numeroEstudiantes];
        //arreglo para el estado de los alumnos (aprobado/reprobado)
        boolean[] estatus = new boolean[numeroEstudiantes];

        //for para recorrer el numero de estudiantes
        for (int i = 0; i < numeroEstudiantes; i++) {
            //llenado de nombre del estudiante
            System.out.println("Ingresa el nombre del estudiante " + (i + 1) + " :");
            nombreEstudiantes[i] = entrada.nextLine();
            Double suma = 0.0;
            //llenar calificaciones
            for (int j = 0; j < 3; j++) {
                System.out.println("Introduce la calificacion " + (j + 1) + " de " + nombreEstudiantes[i]);
                calificaciones[i][j] = Double.parseDouble(entrada.nextLine());
                suma+=calificaciones[i][j];
            }//se terminan de llenar las 3 calificaciones
            promedios[i]= (double) (suma/3);//convertir a double
            //estado del estudiante   , sis e cumple la condicion se llena con un true
            estatus[i]= promedios[i]>=6;
        }

        //Mostrar resultados
        var sumaTotal=0;
        var numAprobados=0;
        System.out.println("Resultados del salón:");

        for (int l=0;l<numeroEstudiantes;l++){
            System.out.println("El estudiante "+nombreEstudiantes[l]+" obtuvo las calificaciones : "+calificaciones[l][0]+" , "+calificaciones[l][1]+" , "+calificaciones[l][2]);
            System.out.printf(nombreEstudiantes[l]+" obtuvo el promedio de %.2f:",promedios[l]);
            System.out.println();
            if (estatus[l]==true){
                System.out.println("El estado de "+nombreEstudiantes[l]+" es aprobado ["+estatus[l]+"]");
            }else {
                System.out.println("El estado de "+nombreEstudiantes[l]+" es reprobado ["+estatus[l]+"]");
            }
            //suma para promedios
            sumaTotal+=promedios[l];
            if (estatus[l]){
                numAprobados++;
            }
        }
        System.out.println("Estadisticas generales:");
        System.out.println("Promedio general del grupo:"+(sumaTotal/numeroEstudiantes));
        System.out.println("Porcentaje de aprobacion: "+(((numAprobados*100)/numeroEstudiantes)));
    }
}
