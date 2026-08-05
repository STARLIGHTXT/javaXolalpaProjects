import java.util.ArrayList;

public class GestionarFiguras {
    static void agregarFigura(ArrayList<Figura> lista,Figura f){
        lista.add(f);//sin validacion de duplicados
    }
    static void mostrarTodas(ArrayList<Figura> lista){
        for (Figura fig: lista){
            fig.mostrarInfo();
        }
    }
    static double calcularAreaTotal(ArrayList<Figura> lista){
        var suma=0.0;
        for (Figura fig : lista){
            suma+=fig.calcularArea();
        }
        return suma;
    }
}
