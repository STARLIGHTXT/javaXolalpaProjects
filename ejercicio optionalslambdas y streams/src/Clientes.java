public class Clientes {
    private int nroCliente;
    private String nombre;
    private String apellido;
    private String direccion;
    private Long telefono;
    //consturctor
    public Clientes(int nroCliente,String nombre,String apellido,String direccion,Long telefono){
        setNroCliente(nroCliente);
        setNombre(nombre);
        setApellido(apellido);
        setDireccion(direccion);
        setTelefono(telefono);
    }
    //getters y setters sin validaciones para ver el funcionamiento de Optional

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNroCliente() {
        return nroCliente;
    }

    public void setNroCliente(int nroCliente) {
        this.nroCliente = nroCliente;
    }

    public Long getTelefono() {
        return telefono;
    }

    public void setTelefono(Long telefono) {
        this.telefono = telefono;
    }
    //metodos

    @Override
    public String toString() {
        return "Clientes{" +
                "apellido='" + apellido + '\'' +
                ", nroCliente=" + nroCliente +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
