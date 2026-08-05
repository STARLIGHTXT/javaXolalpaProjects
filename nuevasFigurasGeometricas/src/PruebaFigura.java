import java.util.Scanner;

public class PruebaFigura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var estado = 0;
        do {
            System.out.println("""
                    1.-Area de un circulo
                    2.-Area de un rectangulo
                    3.-Area de un triangulo
                    4.-Salir""");
            try {
                System.out.println("Ingresa la opcion deseada");
                estado = Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error al ingresar opcion: " + e);
                estado = 0;
                continue;
            }
            switch (estado) {
                case 1 -> {
                    try {
                        System.out.println("=====AREA DEL CIRCULO=====");
                        System.out.println("Ingresa el nombre del circulo:");
                        var nombre = entrada.nextLine();
                        System.out.println("Ingresa el radio:");
                        var radio = Double.parseDouble(entrada.nextLine());
                        Circulo circulo = new Circulo(radio, nombre);
                        circulo.mostrarInfo();
                    } catch (NumberFormatException e) {
                        System.out.println("Error al ingresar texto: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error de validacion: " + e.getMessage());
                    }
                }
                case 2 -> {
                    try {
                        System.out.println("=====AREA DEL RECTANGULO=====");
                        System.out.println("Iingresa el nombre de la figura:");
                        var nombre = entrada.nextLine();
                        System.out.println("Ingresa la base:");
                        var base = Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa la altura:");
                        var altura = Double.parseDouble(entrada.nextLine());
                        Rectangulo rectangulo = new Rectangulo(base, altura, nombre);
                        rectangulo.mostrarInfo();
                    } catch (NumberFormatException e) {
                        System.out.println("Error al ingresar texto: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error de validacion: " + e.getMessage());
                    }
                }
                case 3 -> {
                    try {
                        System.out.println("=====AREA DEL TRIANGULO=====");
                        System.out.println("Ingresa el nombre de la figura:");
                        var nombre = entrada.nextLine();
                        System.out.println("Ingresa la base:");
                        var base = Double.parseDouble(entrada.nextLine());
                        System.out.println("Ingresa la altura:");
                        var altura = Double.parseDouble(entrada.nextLine());
                        Triangulo triangulo = new Triangulo(base, altura, nombre);
                        triangulo.mostrarInfo();
                    } catch (NumberFormatException e) {
                        System.out.println("Error al ingreesar texto: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error de validacion: " + e.getMessage());
                    }
                }
                case 4 -> System.out.println("Salir...");
                default -> System.out.println("Error, opcion ingresada fuera de rango...");
            }
        } while (estado != 4);
    }
}
