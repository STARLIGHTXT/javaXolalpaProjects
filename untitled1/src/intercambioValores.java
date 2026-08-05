import java.util.Scanner;

public class intercambioValores {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var numeroAlumnos=0;
        var sumaCalificaciones=0;
        var promedios=0.0;
        var numAprobados=0;
        var numReprobados=0;
        var maxCalificacion=0.0;
        var minCalificacion=0.0;

        System.out.println("Ingresa el numero de alumnos de tu clase:");
        numeroAlumnos= Integer.parseInt(entrada.nextLine());
        double[] calificaciones=new double[numeroAlumnos];

        for (int i=0;i<numeroAlumnos;i++){
            System.out.println("Ingresa la calificacion "+(i+1)+" :");
            calificaciones[i]= Double.parseDouble(entrada.nextLine());
            maxCalificacion=calificaciones[i];
            if (maxCalificacion>=calificaciones[i]){
                calificaciones[i]=maxCalificacion;
            }else {
                minCalificacion=calificaciones[i];
            }
            sumaCalificaciones+=calificaciones[i];
            if (calificaciones[i]>6.0){
                numAprobados++;
            }else {
                numReprobados++;
            }
        }
        promedios=sumaCalificaciones/numeroAlumnos;

        System.out.println("RESULTADOS:");
        System.out.println("Promedio del salon: "+promedios);
        System.out.println("numAprobados = " + numAprobados);
        System.out.println("numReprobados = " + numReprobados);

    }
}
