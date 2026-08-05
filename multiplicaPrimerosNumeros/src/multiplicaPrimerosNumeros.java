public class multiplicaPrimerosNumeros {
    public static void main(String[] args) {
        //crear un programa que muestre el producto de los primeros 10 numeros impares
        //primeros 10 numeros imares:1,3,5,7,9,11,13,15,17,19
        var contador=1;
        for (int i=0; i<20;i++){

            if (i % 2 !=0){
                System.out.println("numero impar numero "+i);
                contador*=i;
            }
        }
        System.out.println("Resultado de la multiplicacion de los primeros 10 numeros impares:");
        System.out.println("contador = " + contador);
    }
}
