public class Empleado {
    private String nombreEmpleado;
    private String departamento;
    private double salario;
    private int antiguedad;
    private String proyecto;
    //constructor
    public Empleado(String nombreEmpleado,String departamento,double salario,int antiguedad,String proyecto){
        setNombreEmpleado(nombreEmpleado);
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

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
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
                ", nombreEmpleado='" + nombreEmpleado + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                ", proyecto='" + proyecto + '\'' +
                '}';
    }
}
