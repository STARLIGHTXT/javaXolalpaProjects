public class Mayusculas implements TransFormador<String>{
    @Override
    public String transformar(String dato) {
        return dato.toUpperCase();
    }
}
