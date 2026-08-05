public interface Gestionable <T>{
    void agregar(T elemento);
    T buscar(String codigo);
    boolean eliminar(String codigo);
    void listar();
}
