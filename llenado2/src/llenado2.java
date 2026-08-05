public class llenado2 {
    public static void main(String[] args) {
        //declarar 2 arreglos eststiccs ,  y llenar un tercer arreglo con  la info de los dos anteriores
        int[] A={20,19,18,17,16,15,14,13,12,11,10,15};
        int[] B={10,20,30,40,50,60,70,80,90,100,110,17};
        int[] C=new int[24];
        //llenado de C
        int cont=0;
        int m=0;
        while (cont < 12) {
            for (int i=0;i<2;i++){
                C[m]=A[i+cont]; //1.-
                m++;
            }
            for (int i=0;i<2;i++){
                C[m]=B[i+cont];
                m++;
            }
            cont+=2;
        }
        for (int i=0;i<C.length;i++){
            System.out.println(C[i]);
        }
    }
}
