public class FiltroPrecio implements Filtrable<Producto>{
    private double precioMaximo;
    //constructor
    public FiltroPrecio(double precioMaximo){
        setPrecioMaximo(precioMaximo);
    }
    //getters y setters
    public double getPrecioMaximo() {
        return precioMaximo;
    }
    public void setPrecioMaximo(double precioMaximo) {
        if (precioMaximo<=0){
            throw new IllegalArgumentException("El precio maximo no es correcto");
        }
        this.precioMaximo = precioMaximo;
    }
    //metodos e implementaciones

    @Override
    public boolean filtrar(Producto p) {
        return p.getPrecio() <= getPrecioMaximo();
    }
}
