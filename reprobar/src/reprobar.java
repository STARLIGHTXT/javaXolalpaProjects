import java.util.Scanner;

public class reprobar {
    public static void main(String[] args) {
        var matricula="";
        var calificacion=0.0;
        var entrada=new Scanner(System.in);
        double[] calificaciones=new double[5];
        for (int i=0;i< calificaciones.length;i++){
            System.out.println("Alumno No "+(i+1));
            System.out.println("Introduce la matricula del alumno "+(i+1)+" :");
            matricula=entrada.nextLine();
            System.out.println("Introduce la calificacion del alumno "+(i+1)+" :");
            calificaciones[i]=Double.parseDouble(entrada.nextLine());
            if (calificaciones[i]<6 && calificaciones[i]>0){
                System.out.println("El alumno "+(i+1)+" Con matricula "+matricula+" esta reprobado");
            }else if (calificaciones[i]>=6 && calificaciones[i]<=10){
                System.out.println("Alumno aprobado");
            }
        }
    }
}
