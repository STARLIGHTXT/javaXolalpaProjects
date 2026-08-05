import java.util.ArrayList;
import java.util.Scanner;

public class PruebaFiguras {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        ArrayList<Figura>lista = new ArrayList<>();
        var estado=0;
        do {
            System.out.println("""
                    1.-Agregar círculo (pedir nombre y radio)
                    
                    2.-Agregar rectángulo (pedir nombre, base y altura)
                    
                    3.-Agregar triángulo (pedir nombre, base y altura)
                    
                    4.-Mostrar todas las figuras
                    
                    5.-Mostrar área total de todas las figuras
                    
                    6.-Salir""");
            System.out.println("Ingresa la opcion deseada:");
            estado=Integer.parseInt(entrada.nextLine());

            switch (estado){
                case 1->{
                    System.out.println("=====AGREGAR CIRCULO=====");
                    System.out.println("Ingresa el nombre de la figura");
                    var nombre =entrada.nextLine();
                    System.out.println("Ingresa el radio:");
                    var radio = Double.parseDouble(entrada.nextLine());
                    Circulo circulo=new Circulo(nombre,radio);
                    GestionarFiguras.agregarFigura(lista,circulo);
                    break;
                }
                case 2->{
                    System.out.println("=====AGREGAR RECTANGULO=====");
                    System.out.println("Ingresa el nombre de la figura:");
                    var nombre = entrada.nextLine();
                    System.out.println("Ingresa la base:");
                    var base= Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingresa la altura:");
                    var altura=Double.parseDouble(entrada.nextLine());
                    Rectangulo rectangulo=new Rectangulo(nombre,base,altura);
                    GestionarFiguras.agregarFigura(lista,rectangulo);
                    break;
                }
                case 3->{
                    System.out.println("=====AGREGAR TRIANGULO=====");
                    System.out.println("Ingresa el nombre de la figura:");
                    var nombre = entrada.nextLine();
                    System.out.println("Ingresa la base:");
                    var base= Double.parseDouble(entrada.nextLine());
                    System.out.println("Ingresa la altura:");
                    var altura=Double.parseDouble(entrada.nextLine());
                    Triangulo triangulo=new Triangulo(nombre,base,altura);
                    GestionarFiguras.agregarFigura(lista,triangulo);
                    break;
                }
                case 4->{
                    System.out.println("=====MOSTRAR TODAS LAS FIGURAS=====");
                    GestionarFiguras.mostrarTodas(lista);
                    break;
                }
                case 5->{
                    System.out.println("=====MOSTRAR AREA TOTAL DE TODAS LAS FIGURAS=====");
                    System.out.println(GestionarFiguras.calcularAreaTotal(lista));
                    break;
                }
                case 6->{
                    System.out.println("=====SALIR=====");
                    break;
                }
                default -> {
                    System.out.println("Valor fuera de rango...");
                    break;
                }
            }
        }while (estado!=6);
    }
}
