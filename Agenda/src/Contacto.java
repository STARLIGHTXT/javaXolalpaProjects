public class Contacto implements Validable{
    private String nombre;
    private String telefono;
    private String email;
    //CONSTRUCTOR
    public Contacto(String nombre,String telefono,String email){
        setNombre(nombre);
        setTelefono(telefono);
        setEmail(email);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.isEmpty() ){
            throw new IllegalArgumentException("Error al introducir email");
        }
            this.email = email;
        if (!validar()){
            this.email=null;
            throw new IllegalArgumentException("Error de autenticacion en el email");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else throw new IllegalArgumentException("Error al introducir nombre");
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (!telefono.isEmpty()){
            this.telefono = telefono;
        }else {
            throw new IllegalArgumentException("Error al introducir numero");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public boolean validar() {
        if (getEmail()!=null && getEmail().contains("@")){//que la cadena contenga arroba y no sea nula
            int positionArroba=this.email.indexOf("@");//sacamos la posicion del arroba en la cadena
            String  positionDespuesDelArroba=this.email.substring(positionArroba+1);//cortamos la cadena desde la posicion del @+1
            return positionDespuesDelArroba.contains(".");//buscamos el punto en la cadena cortada
        }
        return false;
    }
}
