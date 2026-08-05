public class Empleado {
    private final int idEmpleado;
    private static int contador;
    private String nombre;
    private double sueldo;
    private Double bono;
    //constructor
    public Empleado(String nombre,double sueldo,Double bono){
        idEmpleado=++contador;
        setNombre(nombre);
        setSueldo(sueldo);
        setBono(bono);
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public Double getBono() {
        return bono;
    }

    public void setBono(Double bono) {
        this.bono = bono;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
