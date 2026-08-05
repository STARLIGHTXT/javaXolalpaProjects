public class Productos {
    private final int idproducto;
    private static int contador;
    private String nombreProducto;
    private double precio;
    private Double precioDescuento;
    //constructor
    public Productos(String nombreProducto, double precio, Double precioDescuento){
        idproducto=++contador;
        setNombreProducto(nombreProducto);
        setPrecio(precio);
        setPrecioDescuento(precioDescuento);
    }
    //getters y setters

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {

        this.nombreProducto = nombreProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {

        this.precio = precio;
    }

    public Double getPrecioDescuento() {
        return precioDescuento;
    }

    public void setPrecioDescuento(Double precioDescuento) {//permitir que sea null

        this.precioDescuento = precioDescuento;
    }

    public int getIdproducto() {
        return idproducto;
    }
    //metodos

}
