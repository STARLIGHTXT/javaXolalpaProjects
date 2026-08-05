public class Doctor extends Persona{
    private String cedula;
    public Doctor(String nombre,String cedula){
        super(nombre);
        setCedula(cedula);
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula.isEmpty()){
            throw new IllegalArgumentException("Error al introducir cedula");
        }
        this.cedula = cedula;
    }

    @Override
    public void tipo() {
        System.out.println("Este es un medico");
    }

}
