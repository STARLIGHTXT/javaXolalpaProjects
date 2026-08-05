public class ProcesadorString implements Procesador<String>{
    @Override
    public String procesar(String dato) {
        return dato.toUpperCase();
    }
}
