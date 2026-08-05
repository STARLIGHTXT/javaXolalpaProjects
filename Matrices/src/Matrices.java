public class Matrices {
    public static void main(String[] args) {
        //definir constantes
        final int RENGLONES=2;
        final int COLUMNAS=3;
        //Definir matriz
        int[][] matriz =new int[RENGLONES][COLUMNAS];
        //Llenar matriz
        matriz[0][0]=100;
        matriz[0][1]=200;
        matriz[0][2]=300;

        matriz[1][0]=400;
        matriz[1][1]=500;
        matriz[1][2]=600;
        //recorrer la matriz
        System.out.println("valor 1 [0][0]="+matriz[0][0]);
        System.out.println("valor 5 [0][0]="+matriz[1][1]);
        //recorrer los renglones
        for (int ren=0;ren<RENGLONES;ren++){
            for (int col=0;col<COLUMNAS;col++){
                System.out.println("vaklor ["+ren+"]["+col+"]="+matriz[ren][col]);
            }
        }
    }
}
