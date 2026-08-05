package alumno;

public class PruebaAlumno {
    public static void main(String[] args) {
        Alumno[] alumnos= new Alumno[3];
        Alumno alumno1= new Alumno("Carlos",8.7);
        Alumno alumno2=new Alumno("Daniela",6.3);
        Alumno alumno3=new Alumno("Juan",7.6);

        alumnos[0]=alumno1;
        alumnos[1]=alumno2;
        alumnos[2]=alumno3;

        for (int i=0;i< alumnos.length;i++){
            alumnos[i].mostrar();
        }
    }
}
