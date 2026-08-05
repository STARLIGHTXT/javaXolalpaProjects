public class Coche extends Vehiculo implements Mantenible {
    private int numeroPuertas;

    //CONSTRUCTOR
    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        setNumeroPuertas(numeroPuertas);
    }

    //GETTERS Y SETTERS
    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        if (numeroPuertas > 0) {
            this.numeroPuertas = numeroPuertas;
        } else {
            throw new IllegalArgumentException("El numero de puertas no es correcto...");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public double calcularCostoMantenimiento() {
        return (2026 - getAnio()) * 100 + getNumeroPuertas() * 50;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.printf("Mantenimiento del coche  | Marca: [%s] |  Modelo: [%s] | realizado: cambio de aceite y revision de frenos", getMarca(), getModelo());
    }
}
