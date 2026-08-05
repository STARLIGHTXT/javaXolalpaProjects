public class ProcesadorNumero implements Procesador<Integer>{
    @Override
    public Integer procesar(Integer dato) {
        return dato*2;
    }
}
