public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;

    //Constructor
    public Vehiculo(String marca, String modelo, int anio) {
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
    }

    //GETTERS Y SETTERS
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio > 1900 && anio <= 2026) {
            this.anio = anio;
        } else {
            throw new IllegalArgumentException("Error al ingresar el año...");
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (!marca.isEmpty()) {
            this.marca = marca;
        } else {
            throw new IllegalArgumentException("Error al ingresar marca...");
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (!modelo.isEmpty()) {
            this.modelo = modelo;
        } else {
            throw new IllegalArgumentException("Error al ingresar modelo...");
        }
    }

    //METODOS
    public abstract double calcularCostoMantenimiento();
}
//NOTAS: ESTA ES UNA CLASE ABSTRACTA SU FINALIDAD ES SER UNA CLASE GENERAL , RESPONDE LA PEREGUNTA :  ES UN?, por ejemplo
//un carro es un ? R.- vehiculo  y sus metodos deben implementarse forzosamente en las clases a las que herede
