public class Alumno {
    //Atributos
    String nombre;
    double nota;
    //CONSTRUCTOR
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
            this.nombre="Sin Nombre";
            System.out.println("Error al introducir el nombre");
        }
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if (nota>=0.0 && nota<=10.0){
            this.nota=nota;
        }else {
            this.nota=0.0;
            System.out.println("Error al introducir nota");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+" Nota: "+getNota());
    }
}
