public class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private Double bono;
    private int antiguedad;
    //constructor

    public Empleado(int antiguedad, Double bono, String departamento, String nombre, double salario) {
        this.antiguedad = antiguedad;
        this.bono = bono;
        this.departamento = departamento;
        this.nombre = nombre;
        this.salario = salario;
    }
    //getters y setters

    public int getAntiguedad() {
        return antiguedad;
    }

    public Double getBono() {
        return bono;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }
    //metodos
    public double getSalarioTotal(){
        double bonoVal=(getBono()!=null)? getBono():0.0;
        return getSalario()+bonoVal;
    }
    @Override
    public String toString() {
        return "Empleado{" +
                "antiguedad=" + antiguedad +
                ", nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                ", bono=" + bono +
                '}';
    }
}
