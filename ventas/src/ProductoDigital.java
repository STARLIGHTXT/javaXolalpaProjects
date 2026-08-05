public class ProductoDigital extends Producto{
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
        if (enlaceDescarga.isEmpty()){
            throw new IllegalArgumentException("Error al ingresar enlace de descarga");
        }else {
            this.enlaceDescarga = enlaceDescarga;
        }
    }
    //metodos e implementaciones

    @Override
    public String getTipo() {
        return "Tipo de producto: Digital";
    }

    @Override
    public String toString() {
        return super.toString()+" | Tipo de producto: "+getTipo()+" | Enlace de descarga: "+getEnlaceDescarga();
    }
}
