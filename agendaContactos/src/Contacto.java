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
    //GETTERS Y SETTERS
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (email==null ||email.isEmpty() ){
            throw new IllegalArgumentException("Error al ingresar email");
        }
            this.email = email;
        if (!email.contains("@") || !email.substring(email.indexOf("@") + 1).contains(".")) {
            this.email = null;
            throw new IllegalArgumentException("Error al ingresar email: formato incorrecto");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("Error al ingresar nombre");
        }else {
            this.nombre = nombre;
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono.isEmpty()) {
            throw new IllegalArgumentException("Error al ingresar numero de telefono");
        }else {
            this.telefono = telefono;
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public boolean validar() {
        if (email.contains("@")){
            //sacar el indice de donde se encuentra el arroba
            int indice=email.indexOf("@");
            //en una variable cortar la cadena en ese index +1 para cortar la cadena despues del @
            String cadenaNueva=email.substring(indice+1);
            //hacer variable.contains(".") para ver si la cadena cortada contiene el .
            if (cadenaNueva.contains(".")) {
                return true;
            }
        }
        return false;
    }
    public String toString(){
        StringBuilder cadena=new StringBuilder();
        cadena.append("========================================================================"+"\n");
        cadena.append("Nombre: ").append(getNombre()).append(" | Telefono: ").append(getTelefono()).append(" | Email: ").append(getEmail()).append("\n");
        cadena.append("========================================================================="+"\n");
        return cadena.toString();
    }
}