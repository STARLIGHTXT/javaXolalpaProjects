import java.util.Scanner;

public class ComparacionCadenas {
    public static void main(String[] args) {
        var cadena1="juan";
        var cadena2="juan ";
        var consola="";
        Scanner entrada= new Scanner(System.in);
        System.out.println("Ingresa una cadena:");
        consola=entrada.nextLine();
        if(cadena1==consola){
            System.out.println("son iguales");
        }else {
            System.out.println("son distintas");
        }
    }
}
