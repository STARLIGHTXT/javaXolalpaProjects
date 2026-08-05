public class Electronico extends Producto implements Descontable{
    private int garantiaMeses;
    //CONSTRUCTOR
    public Electronico(String id,String nombre,double precio,int stock,int garantiaMeses){
        super(id, nombre, precio, stock);
        setGarantiaMeses(garantiaMeses);
    }
    //getters y setters

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses<=0){
            throw new IllegalArgumentException("Garantia no valida>0 ");
        }
        this.garantiaMeses = garantiaMeses;
    }
    //metodos e implementaciones

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje>10){
            throw new IllegalArgumentException("El descuento excede el limite permitido Desc>10%");
        }

        return getPrecio()-calcularDescuento(porcentaje);//no modifica el precio original , solo hace el descuento
    }

    @Override
    public double calcularDescuento(double porcentaje) {
        double desc=getPrecio()*(porcentaje/100);
        return desc;
    }

    @Override
    public String toString() {
        return super.toString()+" Garantia en meses :"+getGarantiaMeses();
    }
}
