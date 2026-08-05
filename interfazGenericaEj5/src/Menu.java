import java.util.ArrayList;

public class Menu {
    public static void main(String[] args) {
        ProcesadorString nuevoProceso=new ProcesadorString("Hola");
        System.out.println(nuevoProceso.procesar(nuevoProceso.getDato()));
        ArrayList<Integer>arreglo=new ArrayList<>();
        arreglo.add(5);
        arreglo.add(6);
        arreglo.add(7);
        arreglo.add(8);
        ProcesadorLista nuevoProcesoEntero=new ProcesadorLista();
        nuevoProcesoEntero.entero=arreglo;
        nuevoProcesoEntero.procesar(arreglo);
        for (Integer ent:arreglo){
            System.out.println(ent);
        }
        ProcesadorDouble numeroDouble=new ProcesadorDouble(117);
        System.out.println(numeroDouble.procesar(numeroDouble.getDato()));
    }
}
