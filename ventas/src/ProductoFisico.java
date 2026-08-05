public class ProductoFisico extends Producto{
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
        if (peso>0){
            this.peso = peso;
        }else {
            throw new IllegalArgumentException("Error al ingresar peso");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public String getTipo() {
        return "Tipo de producto: Fisico";
    }
    public double calcularEnvio(){
        return getPeso()*10;
    }

    @Override
    public String toString() {
        return super.toString()+" | Tipo: "+getTipo()+" | Peso: "+getPeso()+" | Envío: "+calcularEnvio();
    }
}
