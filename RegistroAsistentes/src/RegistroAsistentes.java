import java.util.Scanner;

public class RegistroAsistentes {
    public static void main(String[] args) {
        var entrada= new Scanner(System.in);
        var numeroAsistentes=0;
        var edadPromedio=0;
        var sumaEdad=0;
        var masJoven=0;
        var masViejo=0;
        do {
            System.out.println("Ingresa el numero de asistentes:");
            numeroAsistentes=Integer.parseInt(entrada.nextLine());
            if (numeroAsistentes>=3 && numeroAsistentes<=20){
                System.out.println("El numero de asistentes está dentro del rango ...");
                break;
            }else{
                System.out.println("El numero de asistentes no está dentro del rango intentalo denuevo...");
            }
        }while (numeroAsistentes<3 || numeroAsistentes>20);
        String[] nombres=new String[numeroAsistentes];
        int[] edad=new int[numeroAsistentes];
        for (int i=0;i<numeroAsistentes;i++){
            System.out.println("ingresa el nombre del asistente "+(i+1));
            nombres[i]=entrada.nextLine();

            do {
                System.out.println("Ingresa la edad del asistente "+(i+1));
                edad[i]=Integer.parseInt(entrada.nextLine());
                System.out.println((edad[i]>1 && edad[i]<120)?"Edad dentro del rango..."+edad[i] : "Edad fuera de rango"+edad[i]);
                sumaEdad+=edad[i];
                if (edad[i]<masJoven){
                    masJoven=edad[i];
                }else if (edad[i]>masViejo){
                    masViejo=edad[i];
                }
            }while(edad[i]<=1 || edad[i]>=120);
            //edad promedio
            System.out.println("===RESULTADOS===");
            edadPromedio=sumaEdad/numeroAsistentes;
            System.out.println("Edad promedio:"+edadPromedio);
            //asistente mas joven
            System.out.println("masJoven = " + masJoven);
            //asistente mas viejo
            System.out.println("masViejo = " + masViejo);
        }
    }
}
