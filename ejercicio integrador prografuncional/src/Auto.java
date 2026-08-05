public class Auto {
    private String modelo;
    private String marca;
    private Double costo;
    //constructor
    public Auto(){

    }
    public Auto(String modelo,String marca,Double costo){
        setModelo(modelo);
        setMarca(marca);
        setCosto(costo);
    }
    //getters y setters

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        if (costo<=0){
            throw new IllegalArgumentException("Costo ingresado no valido");
        }
        this.costo = costo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca.isEmpty()){
            throw new IllegalArgumentException("Marca no ingresada");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo.isEmpty()){
            throw new IllegalArgumentException("Modelo no ingresado");
        }
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "costo=" + costo +
                ", modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }
}
