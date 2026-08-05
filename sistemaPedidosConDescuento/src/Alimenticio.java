public class Alimenticio extends Producto implements Descontable{
    private String fechaCaducidad;
    //CONSTRUCTOR
    public Alimenticio(String id,String nombre,double precio,int stock,String fechaCaducidad){
        super(id, nombre, precio, stock);
        setFechaCaducidad(fechaCaducidad);
    }
    //getters y setters

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        if (fechaCaducidad.isEmpty()){
            throw new IllegalArgumentException("Fecha de caducidad no ingresada");
        }
        this.fechaCaducidad = fechaCaducidad;
    }
    //metodos e implements

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje>30){
            throw new IllegalArgumentException("Descuento superior a lo permitido");
        }
        return getPrecio()-calcularDescuento(porcentaje);
    }

    @Override
    public double calcularDescuento(double porcentaje) {
        return getPrecio()*(porcentaje/100);
    }

    @Override
    public String toString() {
        return super.toString()+" Fecha caducidad:"+getFechaCaducidad();
    }
}
