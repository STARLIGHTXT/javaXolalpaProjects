import java.util.List;

public class Empleado extends Persona{
    private double salario;
    public Empleado(){

    }
    public Empleado(String nombre,int edad,double salario){
        super(nombre,edad);
        setSalario(salario);
    }
    //getters y setters

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario<=0){
            throw new IllegalArgumentException("Salasrio ingresado no valido");
        }
        this.salario = salario;
    }
    //metodos e implements

    public static void imprimirNombres(List<? extends Persona> lista) {
        for (Persona per:lista){
            System.out.println(per.getNombre());
        }
    }
}
