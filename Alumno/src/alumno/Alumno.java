package alumno;

public class Alumno {
    private String nombre;
    private double nota;
    public Alumno(String nombre,double nota){
    setNombre(nombre);
    setNota(nota);
    }
    //getters y setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="NOMBRE";
            System.out.println("Error...");
        }
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if (nota>0.0 && nota<=10.0){
            this.nota = nota;
        }else{
            this.nota=0;
            System.out.println("Error, fuera de rango...");
        }
    }
    //metodos
    public void mostrar(){
        System.out.println("Nombre: "+getNombre()+" Nota: "+getNota());
    }
}
