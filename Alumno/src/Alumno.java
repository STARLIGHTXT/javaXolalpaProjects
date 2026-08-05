public class Alumno {
    private String nombre;
    private double nota;
    //constructor
    public Alumno(String nombre , double nota){
        setNombre(nombre);
        setNota(nota);
    }
    //GETTERS SETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()) {
            this.nombre = nombre;
        }else {
            this.nombre="Nombre";
        }
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if (nota>=0.0 && nota<=10.0){
            this.nota = nota;
        }else {
            System.out.println("Error al introducir nota");
            this.nota=0.0;
        }
    }
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+" Nota: "+getNota());
    }
    public static void main(String[] args) {
        Alumno[] alumno= new Alumno[3];

        alumno[0] = new Alumno("Carlos",6.5);
        alumno[1]= new Alumno("Daniela",8.7);
        alumno[2]=new Alumno("Juan",6.7);
        for (Alumno value : alumno) {
            value.mostrarInfo();
        }
    }
}
