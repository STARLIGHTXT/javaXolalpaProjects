public class Vehiculo {
    //ATRIBUTOS
    protected String marca;
    protected int velocidadMaxima;
    //CONSTRUCTOR
    public Vehiculo(String marca,int velocidadMaxima){
        setMarca(marca);
        setVelocidadMaxima(velocidadMaxima);
    }
    //GETTERS Y SETTERS
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        if (!marca.isEmpty()){
            this.marca = marca;
        }else {
            this.marca="MARCA";
            System.out.println("Error al ingresar la marca...");
        }
    }
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }
    public void setVelocidadMaxima(int velocidadMaxima) {
        if (velocidadMaxima>0){
            this.velocidadMaxima=velocidadMaxima;
        }else {
            this.velocidadMaxima=0;
            System.out.println("Error al introducir la velocidad");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.println("Marca: "+getMarca()+" Velocidad Maxima: "+getVelocidadMaxima());
    }
}
