public class EmpleadoFijo extends Empleados{
    //ATRIBUTOS
    //CONSTRUCTOR
    public EmpleadoFijo(String nombre,double sueldoBase){
        super(nombre,sueldoBase);
    }
    //GETTERS Y SETTERS
    //METODOS
    @Override
    public double calcularSueldo() {
        return getSueldoBase();
    }

    @Override
    public String toString() {
        return super.toString()+" | Tipo de empleado: Fijo";
    }
}
