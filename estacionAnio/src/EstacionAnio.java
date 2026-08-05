import java.util.Scanner;

public class EstacionAnio {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        System.out.println("Ingresa el valor de un mes del año:");
        var mes=entrada.nextInt();
//        if (mes==1 || mes==2 || mes==3){
//            System.out.println("invierno");
//        }else  if (mes==4 || mes==5 || mes==6){
//            System.out.println("primavera");
//        }else  if (mes==7 || mes==8 || mes==9){
//            System.out.println("verano");
//        }else  if (mes==10 || mes==11 || mes==12){
//            System.out.println("otoño");
//        }else{
//            System.out.println("Estación desconocida...");
//        }
        switch (mes){
            case 1,2,3:
                System.out.println("invierno");
                break;
            case 4,5,6:
                System.out.println("primavera");
                break;
            case 7,8,9:
                System.out.println("verano");
                break;
            case 10,11,12:
                System.out.println("otoño");
                break;
            default:
                System.out.println("Estacion desconocida");
                break;
        }
    }
}
