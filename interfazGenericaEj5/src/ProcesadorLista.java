import java.util.ArrayList;

public class ProcesadorLista implements Procesador<ArrayList<Integer>>{
    ArrayList<Integer> entero;
    public ProcesadorLista(){
        entero=new ArrayList<>();
    }

    public ArrayList<Integer> getEntero() {
        return entero;
    }

    public void setEntero(ArrayList<Integer> entero) {
        this.entero = entero;
    }
    //implementaciones

    @Override
    public ArrayList<Integer> procesar(ArrayList<Integer> dato) {
       for (int i=0;i<dato.size();i++){
           dato.set(i,dato.get(i)*2);
       }
       return dato;
    }

}
