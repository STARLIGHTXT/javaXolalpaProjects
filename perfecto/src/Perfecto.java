public class Perfecto {
    public static void main(String[] args) {
        //que es un numero perfecto?
        //la suma de sus divisores propios positivos dan como reultado el mismo numero
        //ningun divisor propio puede ser mayor que la mitad excepto el mismo numero

        for (int i=1;i<=1000;i++){
            int acumulador=0;
            for (int j=1;j<i;j++){
                // System.out.println(i+" = " + acumulador);
                if (i%j==0 && j!=i) acumulador = acumulador + j;
            }if (acumulador==i) System.out.println(i + " es un número perfecto");


        }
    }
}
