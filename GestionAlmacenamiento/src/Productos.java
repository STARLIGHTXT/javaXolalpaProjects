public abstract class Productos {
    private String codigo;
    private String nombre;
    private double precio;
    //constructor
    public Productos(String codigo,String nombre,double precio){
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
    }
    //getters y setters

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (!codigo.isEmpty()){
            this.codigo = codigo;
        }else {
            throw new IllegalArgumentException("El codigo esta vacio");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            throw new IllegalArgumentException("El nombre esta vacio");
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0){
            throw new IllegalArgumentException("El precio no es correcto");
        }else {
            this.precio = precio;
        }
    }
    //METODOS E IMPLEMENTACIONES
    public abstract String getTipo();
    public String toString(){
        return "Código:"+getCodigo()+" | Nombre:"+getNombre()+" | Precio:"+getPrecio();
    }
}
