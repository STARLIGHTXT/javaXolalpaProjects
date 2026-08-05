public class Producto {
    private String Nombre;
    private double costo;
    private Integer stock;
    //constructor
    public Producto(String nombre,double costo,Integer stock){
        setNombre(nombre);
        setCosto(costo);
        setStock(stock);
    }
    //getters y setters

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        if (costo<=0){
            throw new IllegalArgumentException("Precio no valido");
        }
        this.costo = costo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no introducido");
        }
        Nombre = nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {//validar con optional
        this.stock = stock;
    }
    //metodos

    @Override
    public String toString() {
        return "Producto{" +
                "costo=" + costo +
                ", Nombre='" + Nombre + '\'' +
                ", stock=" + stock +
                '}';
    }
}
