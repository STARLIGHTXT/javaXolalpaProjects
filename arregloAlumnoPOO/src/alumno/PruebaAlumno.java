package alumno;

public class PruebaAlumno {
    public static void main(String[] args) {
        String[] alumnos={"Carlos","Daniela","Juan"};
        double[] notas={8,7,5};
        for (int i=0;i<3;i++){
            Alumno alumno1= new Alumno(alumnos[i],notas[i]);
            alumno1.mostrar();
        }
    }
}
