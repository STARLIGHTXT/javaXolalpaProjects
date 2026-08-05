import java.util.ArrayList;
import java.util.List;

public class Contenedor <T>{
    private List<T>elementos;
    //constructor
    public Contenedor(){
        elementos=new ArrayList<>();
    }
    public void agregarElemento(T elemento){
        elementos.add(elemento);
    }
    public void agregarTodos(List<? extends  T>items){

    }
}
