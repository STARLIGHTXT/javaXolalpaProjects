public class ProductoElectronico extends Producto{
    //constructor
    public ProductoElectronico(String nombre,double precio,int stock){
        super(nombre, precio, stock);
    }
    //metodos e implementaciones

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje>10){
            throw new IllegalArgumentException("El descuento es demasiado alto...");
        }
        double descuento=getPrecio()*(porcentaje/100);
        return getPrecio()-descuento;
    }
}
