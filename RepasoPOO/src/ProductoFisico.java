public class ProductoFisico extends Producto implements Enviable{
    private double peso;
    //constructor
    public ProductoFisico(String nombre,double precio,int stock,double peso){
        super(nombre, precio, stock);
        setPeso(peso);
    }
    //getters y setters

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso<0){
            throw new IllegalArgumentException("Peso inmgresado no valido");
        }
        this.peso = peso;
    }
    //metodos e implementaciones

    @Override
    public double calcularCostoEnvio() {
        return getPeso()*10;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecio()+calcularCostoEnvio();
    }

    @Override
    public String toString() {
        return super.toString()+" Peso:"+getPeso()+" Costo envío:"+calcularCostoEnvio()+" Soy un producto fisico";
    }
}
