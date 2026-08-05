public class ValidadorEmail implements Validador<String>{
    @Override
    public boolean validar(String elemento) {
        if (elemento.contains("@")){
            return true;
        }
        return false;
    }
}
