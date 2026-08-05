import java.util.ArrayList;
import java.util.List;

public class Repositorio <T>{
    List<T>lista;
    public Repositorio(){
        lista=new ArrayList<>();
    }
    public void  agregar(T elemento){
        lista.add(elemento);
    }
    public void copiar(List<? extends T>origen){
        lista.addAll(origen);
    }
    public void moverA(List<? super T>destino){
        destino.addAll(lista);
    }
    public void mostrar(){
        for (Object list:lista){//object porque no se sabe de que tipo es lista
            System.out.println(list);
        }
    }
}
