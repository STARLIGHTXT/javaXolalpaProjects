public class ProductoAlimenticio extends Producto{
    public ProductoAlimenticio(String nombre,double precio,int stock){
        super(nombre, precio, stock);
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje>30){
            throw new IllegalArgumentException("El descuento aplicado es demasiado grande ");
        }
        double descuento=getPrecio()*(porcentaje/100);
        return getPrecio()-descuento;
    }
}
