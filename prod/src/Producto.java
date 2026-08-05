public class Producto {
    private String nombre;
    private String categoria;
    private double costo;
    private Double descuento;
    //constructor
    public Producto(String nombre,String categoria,double costo,Double descuento){
        setNombre(nombre);
        setCategoria(categoria);
        setCosto(costo);
        setDescuento(descuento);
    }
    //getters y setters

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //metodos

    @Override
    public String toString() {
        return "Producto{" +
                "categoria='" + categoria + '\'' +
                ", nombre='" + nombre + '\'' +
                ", costo=" + costo +
                ", descuento=" + descuento +
                '}';
    }
}
