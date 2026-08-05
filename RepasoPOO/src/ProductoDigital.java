public class ProductoDigital extends  Producto{
    private String enlaceDescarga;
    //constructor
    public ProductoDigital(String nombre,double precio,int stock,String enlaceDescarga){
        super(nombre, precio, stock);
        setEnlaceDescarga(enlaceDescarga);
    }
    //getters y setters

    public String getEnlaceDescarga() {
        return enlaceDescarga;
    }

    public void setEnlaceDescarga(String enlaceDescarga) {
        if (enlaceDescarga.trim().isEmpty()){
            throw new IllegalArgumentException("Enlace de descarga no ingresado");
        }
        this.enlaceDescarga = enlaceDescarga;
    }
    //metodos e implementaciones

    @Override
    public double calcularPrecioFinal() {
        return getPrecio();
    }

    @Override
    public String toString() {
        return super.toString()+" Enlace de descarga: "+getEnlaceDescarga()+" SOY UN PRODUCTO DIGITAL";
    }
}
