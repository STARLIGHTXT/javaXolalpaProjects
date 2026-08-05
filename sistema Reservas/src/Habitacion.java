public class Habitacion {
    //ATRIBUTOS
    private int numero;
    private String tipo;
    private double precioPorNoche;
    //CONSTRUCTOR
    public Habitacion(int numero,String tipo,double precioPorNoche){
        setNumero(numero);
        setTipo(tipo);
        setPrecioPorNoche(precioPorNoche);
    }
    //GETTERS Y SETTERS
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        if (numero>0){
            this.numero = numero;
        }else {
            this.numero=0;
            System.out.println("Error al introducir numero...");
        }
    }
    public double getPrecioPorNoche() {
        return precioPorNoche;
    }
    public void setPrecioPorNoche(double precioPorNoche) {
        if (precioPorNoche>0.0){
            this.precioPorNoche = precioPorNoche;
        }else {
            this.precioPorNoche=0.0;
            System.out.println("Error al introducir precio...");
        }
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        if (!tipo.isEmpty()){
            this.tipo = tipo;
        }else {
            this.tipo="simple";
            System.out.println("Error se le asignó tipo simple...");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.printf("Habitacion: %d | Tipo: %s | Precio: %.2f",getNumero(),getTipo(),getPrecioPorNoche());
        System.out.println();
    }
}
