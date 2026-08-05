import java.util.ArrayList;

public class Almacen<T extends Productos> implements Gestionable<T> {//INDICA QUE SOLO PERMITIRA TIPOS DE DATO RELACIONADOS CON LA CLASE ProductO
    private ArrayList<T> productos;

    //constructor
    public Almacen() {
        productos = new ArrayList<>();
    }
    //getters y setters

    public ArrayList<T> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<T> productos) {
        if (productos.isEmpty()) {
            throw new IllegalArgumentException("La lista sigue vacia");
        }
        this.productos = productos;
    }

    @Override
    public void agregar(T elemento) {//elemento es un objeto de tipo Alimenticio o Electronico por lo que puedo extraer su coidgo
        for (T elem : productos) {
            if (elem.getCodigo().equalsIgnoreCase(elemento.getCodigo())) {
                throw new IllegalArgumentException("Producto repetido");
            }
        }
        System.out.println("Producto agregado correctamente");
        productos.add(elemento);
    }

    @Override
    public T buscar(String codigo) {
        for (T prod: productos){
            if (prod.getCodigo().equalsIgnoreCase(codigo)){
                return prod;
            }
        }
        return null;
    }
//no hacer el remove dentro del for
    @Override
    public boolean eliminar(String codigo) {
        T objetoAEliminar = null;

        for (T prod : productos) {
            if (prod.getCodigo().equalsIgnoreCase(codigo)) {
                objetoAEliminar = prod;
                break; // Salimos de inmediato para no seguir buscando
            }
        }

        if (objetoAEliminar != null) {
            productos.remove(objetoAEliminar); // Borrado seguro fuera del bucle
            return true;
        }
        return false;
    }

    @Override
    public void listar() {
        for (T prod:productos){
            System.out.println(prod.toString());
        }
    }
}
