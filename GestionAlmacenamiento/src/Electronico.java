public class Electronico extends Productos{
    private int garantiaMeses;
    //CONSTRUCTOR
    public Electronico(String codigo,String nombre,double precio,int garantiaMeses){
        super(codigo,nombre,precio);
        setGarantiaMeses(garantiaMeses);
    }
    //GETTERS Y SETTERS

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses<=0){
            throw new IllegalArgumentException("Error al ingresar garantía");
        }else {
            this.garantiaMeses = garantiaMeses;
        }
    }
    //metodos e implementaciones

    @Override
    public String getTipo() {
        return "Producto Electronico";
    }

    @Override
    public String toString() {
        return super.toString()+" | Garantía:"+getGarantiaMeses()+" meses.";
    }
}
