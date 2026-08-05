
    class Empleado {
    private String Nombre;
    private double salario;
    private int antiguedad;
    //Constructor
    public Empleado(String nombre, double salario, int antiguedad){
        setNombre(nombre);
        setSalario(salario);
        setAntiguedad(antiguedad);
    }
    //getters y setters

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    //metodos

    @Override
    public String toString() {
        return "Empleados{" +
                "antiguedad=" + antiguedad +
                ", Nombre='" + Nombre + '\'' +
                ", salario=" + salario +
                '}';
    }
}
