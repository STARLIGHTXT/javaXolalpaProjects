import java.util.List;

public class Genericos2 {
    public static <T> void intercambiar(T[] arreglo,int i,int j){
        if (i<0 || i>arreglo.length-1 || j<0 || j> arreglo.length){
            throw new IndexOutOfBoundsException("Indices ingresados fuera de rango");
        }else {
            T valor =arreglo[i];
            arreglo[i]=arreglo[j];
            arreglo[j]=valor;
        }
    }
    public static void main(String[] args) {
        Integer[] numeros={10,20,30,40};
        String[] nombres={"Ana","Carlos","Juan","Martha"};
        System.out.println("Arreglo antes de intercambiar:");
        for (String nomb: nombres){
            System.out.println(nomb);
        }
        System.out.println("======Intercambiando valores=====");
        intercambiar(nombres,0,3);
        for (String nomb: nombres){
            System.out.println(nomb);
        }
        System.out.println("=====Ahora con numeros=====");
        for (Integer num:numeros){
            System.out.println(num);
        }
        System.out.println("=====INTERCAMBIANDO=====");
        intercambiar(numeros,0,3);
        for (Integer num:numeros){
            System.out.println(num);
        }
    }
}
