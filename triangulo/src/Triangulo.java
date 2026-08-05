public class Triangulo {
    public static void main(String[] args) {
        for (int i=1;i<=5;i++){//numero de filas

            for (int j=5;j>=i;j--){
                //imprime asteriscos
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                //imprime asteriscos
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
