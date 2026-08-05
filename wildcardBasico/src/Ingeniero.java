public class Ingeniero extends Persona{
    private String especialidad;
    public Ingeniero(String nombre,String especialidad){
        super(nombre);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad.isEmpty()){
            throw new IllegalArgumentException("Error al intoducir especialidad");
        }
        this.especialidad = especialidad;
    }

    @Override
    public void tipo() {
        System.out.println("Este es un ingeniero");
    }
}
