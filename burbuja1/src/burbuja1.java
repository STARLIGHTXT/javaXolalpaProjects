public class burbuja1 {
    public static void main(String[] args) {
        int[] numero={5,2,9,1,7,3,8,4,6};
        System.out.println("Arreglo antes de la burbuja:");
        for (int i=0;i<numero.length;i++){
            System.out.print(numero[i]+" ");
        }
        System.out.println();
        System.out.println("Arreglo implementando la burbuja:");
        for (int i=0;i<numero.length-1;i++){
            for (int j=0;j<numero.length-1;j++){
                if (numero[j]>numero[j+1]){
                    var aux=numero[j];
                    numero[j]=numero[j+1];
                    numero[j+1]=aux;
                }
            }
        }
        for (int i=0;i<numero.length;i++){
            System.out.print(numero[i]+" ");
        }
    }
}
