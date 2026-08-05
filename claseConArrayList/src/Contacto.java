public class Contacto {
    private String nombre;
    private String telefono;
    //CONSTRUCTOR
    public Contacto(String nombre,String telefono){
        setNombre(nombre);
        setTelefono(telefono);
    }
    //SETTERS Y GETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Nombre";
            System.out.println("Error al introducir nombre...");
        }
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        if (!telefono.isEmpty()){
            this.telefono = telefono;
        }else {
            this.telefono="5567456788";
            System.out.println("Error al introducir telefono...");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+" | Telefono: "+getTelefono());
    }
}
