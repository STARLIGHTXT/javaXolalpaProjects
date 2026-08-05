import java.util.Scanner;

public class calificaciones {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        var tam=0;
        var contadorAprobados=0;
        var contReprobados=0;
        System.out.println("Ingresa la cantidad de alumnos a evaluar:");
        tam=Integer.parseInt(entrada.nextLine());
        //declaracion del arreglo para catidad de alumnos
        String[] nombreAlumnos=new String[tam];
        Double[] calificaciones=new Double[tam];
        for (int i=0;i<tam;i++){
            System.out.println("Introduce el nombre del alumno "+(i+1)+" :");
            nombreAlumnos[i]=entrada.nextLine();
            System.out.println("Introduce la calificacion para el alumno "+(i+1)+" :");
            calificaciones[i]= Double.parseDouble(entrada.nextLine());
            if (calificaciones[i]>6){
                contadorAprobados++;
            }
        }

        //presentar la informacion
        for (int j=0;j< nombreAlumnos.length;j++){
            //alumnos de excelencia
            if (calificaciones[j]>=9 || calificaciones[j]==10){
                System.out.println(nombreAlumnos[j]+" Es alumno de excelencia con calificaciones de "+calificaciones[j]);
            }
            if (calificaciones[j]>=6 && calificaciones[j]<9){
                System.out.println("El alumno "+nombreAlumnos[j]+" Es un alumno aprobado con la calificacion de "+calificaciones[j]);
            }
            if (calificaciones[j]<6 &&calificaciones[j]>=0){
                System.out.println("El alumno "+nombreAlumnos[j]+" esta reprobado con la califivacion de "+calificaciones[j]);
                contReprobados++;
            }
        }
        System.out.println("El numerom de aprobados es "+contadorAprobados);
        System.out.println("El numerom de reprobados es  es :"+contReprobados);

    }
}
