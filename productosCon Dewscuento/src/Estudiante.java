public class Estudiante {
    private String nombre;
    private int edad;
    private double promedio;
    private String curso;
    //constructor
    public Estudiante(){

    }
    public Estudiante(String nombre,int edad,double promedio,String curso){
        setNombre(nombre);
        setEdad(edad);
        setPromedio(promedio);
        setCurso(curso);
    }
    //getters y setters

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        if (curso.isEmpty()){
            throw new IllegalArgumentException("Campo curso esta vacio");
        }
        this.curso = curso;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad<=0 || edad>120){
            throw new IllegalArgumentException("Edad ingresada no valida");
        }
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("Nombre no ingresado");
        }
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio<=0 || promedio>10){
            throw new IllegalArgumentException("Promedio ingresado no valido");
        }
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "curso='" + curso + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", promedio=" + promedio +
                '}';
    }
}
