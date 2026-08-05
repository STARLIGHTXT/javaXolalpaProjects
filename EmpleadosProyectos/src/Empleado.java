public class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private int antiguedad;
    private String proyecto;
    //constructor
    public Empleado(String nombre,String departamento,double salario,int antiguedad,String proyecto){
        setNombre(nombre);
        setDepartamento(departamento);
        setSalario(salario);
        setAntiguedad(antiguedad);
        setProyecto(proyecto);
    }
    //getters y setters

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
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
        return "Empleado{" +
                "antiguedad=" + antiguedad +
                ", nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                ", proyecto='" + proyecto + '\'' +
                '}';
    }
}
