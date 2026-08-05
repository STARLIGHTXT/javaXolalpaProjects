public class Moto extends Vehiculo implements Mantenible {
    private int cilindarada;

    //CONSTRUCTOR
    public Moto(String marca, String modelo, int anio, int cilindarada) {
        super(marca, modelo, anio);
        setCilindarada(cilindarada);
    }

    //GETTERS Y SETTERS
    public int getCilindarada() {
        return cilindarada;
    }

    public void setCilindarada(int cilindarada) {
        if (cilindarada > 0) {
            this.cilindarada = cilindarada;
        } else {
            throw new IllegalArgumentException("Error al ingresar cilindrada...");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public double calcularCostoMantenimiento() {
        return (2026 - getAnio()) * 80 + getCilindarada() * 0.5;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.printf("Mantenimiento de la moto | Marca: [%s] | Modelo: [%s] | realidazo: cambio de bujías y revisión de cadena.", getMarca(), getModelo());
        System.out.println();
    }
}
