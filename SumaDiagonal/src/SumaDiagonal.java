import java.util.Scanner;

public class SumaDiagonal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int renglones, columnas;
        int acum=0;
        System.out.println("Introduce la cantidad de renglones:");
        renglones= Integer.parseInt(entrada.nextLine());
        System.out.println("Introduce la cantidad de columnas:");
        columnas= Integer.parseInt(entrada.nextLine());
        //definicion de la matriz
        int[][] matriz =new int[renglones][columnas];
        for (int ren=0;ren<renglones;ren++){
            for (int col=0;col<columnas;col++){
                System.out.println("Valor Matriz["+ren+"]["+col+"]");
                matriz[ren][col]= Integer.parseInt(entrada.nextLine());
                if (ren ==col){
                    acum+=matriz[ren][col];
                }
            }
        }

        for (int ren=0;ren<renglones;ren++){
            for (int col=0;col<columnas;col++){
                System.out.println("Valor Matriz["+ren+"]["+col+"] ="+matriz[ren][col]);
            }
        }
        System.out.println("Suma Diagonal:"+acum);

    }
}
