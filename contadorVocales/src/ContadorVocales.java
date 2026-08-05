import java.util.Scanner;

public class ContadorVocales {
    public static void main(String[] args) {
        var entrada=new Scanner(System.in);
        var cadena="";
        var contador=0;
        System.out.println("Ingresa una frase:");
        cadena=entrada.nextLine();
        for (int i=0;i<cadena.length();i++){
            char c=cadena.charAt(i);
            char minus=Character.toLowerCase(c);
            if(minus=='a'||minus=='e'||minus=='i'||minus=='o'||minus=='u'){
                contador++;
            }
        }
        System.out.println("la frase: "+cadena+" tiene "+contador+" vocales");
    }
}
