public class Empleados {
    private String nombre;
    private String departamento;
    private double salario;
    private int anios;
    //constructor
    public Empleados(String nombre,String departamento,double salario,int anios){
        setNombre(nombre);
        setDepartamento(departamento);
        setSalario(salario);
        setAnios(anios);
    }
    //getters y setters

    public int getAnios() {
        return anios;
    }

    public void setAnios(int anios) {
        if (anios<=0){
            throw new IllegalArgumentException("Alos ingresados no validos");
        }
        this.anios = anios;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if (departamento.trim().isEmpty()){
            throw new IllegalArgumentException("Departamento no ingresado");
        }
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no ingresado");
        }
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario<=0){
            throw new IllegalArgumentException("Salario ingresado no valido");
        }
        this.salario = salario;
    }
    //metodos

    @Override
    public String toString() {
        return "Empleados{" +
                "anios=" + anios +
                ", nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                '}';
    }
}
