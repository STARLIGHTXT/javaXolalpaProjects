public class EmpleadoFijo extends Empleado{
    //Atributos
    private double sueldoMensual;
    //CONSTRUCTOR
    public EmpleadoFijo(String nombre,int id,double sueldoMensual){
        super(nombre, id);
        setSueldoMensual(sueldoMensual);
    }
    //GETTERS Y SETTERS
    public double getSueldoMensual() {
        return sueldoMensual;
    }
    public void setSueldoMensual(double sueldoMensual) {
        if (sueldoMensual>0){
            this.sueldoMensual = sueldoMensual;
        }else {
            this.sueldoMensual=0.0;
            System.out.println("Error en el sueldo");
        }
    }
    //METODOS
    @Override
    public double calcularSueldo(){
        return this.sueldoMensual;
    }
    @Override
    public void mostrarInfo() {
        System.out.printf("ID: %d | Nombre: %s | Sueldo Mensual: %.2f%n",getId(),getNombre(),getSueldoMensual());
    }
}
