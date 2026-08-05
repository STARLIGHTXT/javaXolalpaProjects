public class Contacto {
    private String nombre;
    private String telefono;
    private String email;
    //Constructor
    public Contacto(String nombre,String telefono,String email){
        setNombre(nombre);
        setTelefono(telefono);
        setEmail(email);
    }
    //GETTERS Y SETTERS
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (!email.isEmpty()){
            this.email = email;
        }else {
            this.email="noemail@gmail.com";
            System.out.println("Error al introducir email...");
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="NOMBRE";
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
            this.telefono="##########";
            System.out.println("Error al introducir telefono...");
        }
    }
    //Metodos
    public String toString(){
        return "Nombre: "+getNombre()+" | Telefono: "+getTelefono()+" | Email: "+getEmail();
    }
}
