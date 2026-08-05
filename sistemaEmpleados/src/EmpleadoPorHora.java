public class EmpleadoPorHora extends Empleado{
    private int horasTrabajadas;
    private double tarifaPorHora;
    //CONSTRUCTOR
    public EmpleadoPorHora(String nombre,int id,int horasTrabajadas,double tarifaPorHora){
        super(nombre,id);
        setHorasTrabajadas(horasTrabajadas);
        setTarifaPorHora(tarifaPorHora);
    }
    //GETTERS Y SETTERS
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas>=0){
            this.horasTrabajadas = horasTrabajadas;
        }else {
            this.horasTrabajadas=0;
            System.out.println("Error en horas trabajadas");
        }
    }
    public double getTarifaPorHora() {
        return tarifaPorHora;
    }
    public void setTarifaPorHora(double tarifaPorHora) {
        if (tarifaPorHora>0){
            this.tarifaPorHora = tarifaPorHora;
        }else {
            this.tarifaPorHora=0;
            System.out.println("Error en la tarifa por hora");
        }
    }
    //METODOS
    @Override
    public double calcularSueldo(){
        return horasTrabajadas*tarifaPorHora;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("Horas trabajadas: %d | Tarifa por hora: %.2f | Sueldo calculado: %.2f%n",getHorasTrabajadas(),getTarifaPorHora(),calcularSueldo());
    }
}
