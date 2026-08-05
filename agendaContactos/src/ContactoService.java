public interface ContactoService {
    public abstract boolean agregarContacto(Contacto c);
    public abstract void  mostrarTodos();
    public abstract Contacto buscarPorNombre(String nombre);
}
