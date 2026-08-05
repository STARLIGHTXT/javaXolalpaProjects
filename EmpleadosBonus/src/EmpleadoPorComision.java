public class EmpleadoPorComision extends Empleados{
    private double ventaIndependiente;
    public EmpleadoPorComision(String nombre, double sueldoBase,double ventaIndependiente){
        super(nombre,sueldoBase);
        setVentaIndependiente(ventaIndependiente);
    }
    public double getVentaIndependiente() {
        return ventaIndependiente;
    }
    public void setVentaIndependiente(double ventaIndependiente) {
        this.ventaIndependiente = ventaIndependiente;
    }
    @Override
    public double calcularSueldo() {
        return getSueldoBase()+(getVentaIndependiente()*0.1);
    }
    @Override
    public String toString() {
        return super.toString()+" | Tipo de empleado: Por comision"+" | Sueldo: "+calcularSueldo();

    }
}
