public class ProcesadorDouble implements Procesador<Double>{
    private double dato;
    public ProcesadorDouble(double dato){
        setDato(dato);
    }

    public double getDato() {
        return dato;
    }

    public void setDato(double dato) {
        this.dato = dato;
    }

    @Override
    public Double procesar(Double dato) {
        return dato;
    }
}
