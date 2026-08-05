public class Coche extends Vehiculo {
    private int numeroPuertas;
    //constructor
    public Coche(String marca,int velocidadMaxima,int numeroPuertas){
        super(marca,velocidadMaxima);
        setNumeroPuertas(numeroPuertas);
    }
    //SETTERS Y GETTERS
    public int getNumeroPuertas() {
        return numeroPuertas;
    }
    public void setNumeroPuertas(int numeroPuertas) {
        if (numeroPuertas>0){
            this.numeroPuertas = numeroPuertas;
        }else {
            this.numeroPuertas=4;
            System.out.println("Error al introducri numero de puertas...");
        }
    }
    //METODOS
    @Override
    public void mostrarInfo() {
        System.out.println("Marca: "+getMarca()+" Velocidad Maxima: "+getVelocidadMaxima()+" Numero de puertas: "+getNumeroPuertas());
    }
}
