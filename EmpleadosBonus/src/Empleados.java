public abstract class Empleados {
    private String nombre;
    private double sueldoBase;
    //CONSTRUCTOR
    public Empleados(String nombre,double sueldoBase){
        setNombre(nombre);
        setSueldoBase(sueldoBase);
    }
    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            throw new IllegalArgumentException("El nombre está vacio");
        }
    }
    public double getSueldoBase() {
        return sueldoBase;
    }
    public void setSueldoBase(double sueldoBase) {
        if (sueldoBase>=0){
            this.sueldoBase = sueldoBase;
        }else {
            throw new IllegalArgumentException("El sueldo ingresado no es valido...");
        }
    }
    //metodos
    public abstract double calcularSueldo();
    public String toString(){
        return "Nombre: "+getNombre()+" | Sueldo Base: "+getSueldoBase();
    }
}
