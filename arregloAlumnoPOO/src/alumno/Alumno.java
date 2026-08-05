package alumno;

public class Alumno {
    public String nombre;
    public double nota;
    public Alumno(String nombre,double nota){
        setNombre(nombre);
        setNota(nota);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            System.out.println("Error...");
        }
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota>=0 && nota<=10){
            this.nota = nota;
        }else {
            System.out.println("Error...");
        }
    }

    public void mostrar(){
        System.out.println("Nombre: "+getNombre()+" Nota: "+getNota());
    }
}
