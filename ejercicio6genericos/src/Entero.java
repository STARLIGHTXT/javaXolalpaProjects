public class Entero implements TransFormador<Integer>{
    @Override
    public Integer transformar(Integer dato) {
        return dato*2;
    }
}
