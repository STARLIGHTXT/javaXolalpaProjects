public class ProcesadorString implements Procesador<String>{
    private String dato;
    //constructor
    public ProcesadorString(String dato){
        setDato(dato);
    }
    //getters y setters

    public String getDato() {
        return dato;
    }

    public void setDato(String dato) {
        if (dato.isEmpty()){
            throw new IllegalArgumentException("Error al ingresar dato String");
        }
        this.dato = dato;
    }

    @Override
    public String procesar(String dato) {
        return getDato().toUpperCase();
    }
}
