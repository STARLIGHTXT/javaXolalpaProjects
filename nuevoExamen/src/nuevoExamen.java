import java.util.Scanner;

public class nuevoExamen {
    static void mostrarTemperaturas(double[] temperaturas){//unico metodo que puede imprimir
        for (int i=0;i<temperaturas.length;i++){
            System.out.println("Temperatura "+(i+1)+" : "+temperaturas[i]+"°C");
        }
    }
    static double promedioTemperaturas(double[]  temperaturas){
        double sumaTemperaturas=0.0;
        double promedio=0.0;
        for (int i=0;i<temperaturas.length;i++){
            sumaTemperaturas+=temperaturas[i];
        }
        return promedio=sumaTemperaturas/temperaturas.length;
    }
    static double temperaturaMaxima(double[] temperaturas){
        double valorMinimo= Double.MIN_VALUE;
        for (int i=0;i<temperaturas.length;i++){
            if (temperaturas[i]>valorMinimo){
                valorMinimo=temperaturas[i];
            }
        }
        return valorMinimo;
    }
    static double temperaturaMinima(double[] temperaturas){
        double valorMaximo= Double.MAX_VALUE;
        for (int i=0;i<temperaturas.length;i++){
            if (temperaturas[i]<valorMaximo){
                valorMaximo=temperaturas[i];
            }
        }
        return valorMaximo;
    }
    static int buscaTemperatura(double[] temperaturas,double buscaTemperatura){
        for (int i=0;i<temperaturas.length;i++){
            if (temperaturas[i]==buscaTemperatura){
                return i;
            }
        }
        return -1;
    }
    static void factorDeCorreccion(double[] temperaturas, double factor){//Estoy pasando la referencia en memoria del arreglo origianl
        //por lo que  no necesito devolver nada ya que estoy modificando directamente el arreglo original
        for (int i=0;i<temperaturas.length;i++){
            temperaturas[i]*=factor;
        }
    }
    static void ordenarMenorAMayor(double[] temperaturas) {
        double aux=0.0;
        for (int i=0;i<temperaturas.length-1;i++){
            for (int j=0;j<temperaturas.length-1;j++){
                if (temperaturas[j]>temperaturas[j+1]){
                    aux=temperaturas[j];
                    temperaturas[j]=temperaturas[j+1];
                    temperaturas[j+1]=aux;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] temperaturas=null;
        int selector=0;
        double factor=0.0;
        double temperaturaBuscar=0.0;
        while (selector!=7){
            System.out.println("""
                    === SISTEMA DE TEMPERATURAS ===
                    1. Registrar temperaturas (7 días)
                    2. Mostrar temperaturas
                    3. Ver estadísticas
                    4. Buscar temperatura
                    5. Aplicar factor de corrección
                    6. Ordenar temperaturas (menor a mayor)
                    7. Salir""");
            System.out.println("Ingresa tu seleccion :");
            selector=Integer.parseInt(entrada.nextLine());
            switch (selector){
                case 1->{
                    //Recien aca debería de poner el tamaño del arreglo , esto para  poner la validacion
                    //en cada opcion de que el arreglo no sea null  y que deben de llenar primero el case 1
                    temperaturas=new double[7];
                    System.out.println("=====REGISTRAR TEMPERATURAS=====");
                    for (int i=0; i<temperaturas.length;i++){
                        do {
                            System.out.println("Ingresa la temperatura para el dia "+(i+1));
                            temperaturas[i]=Double.parseDouble(entrada.nextLine());
                        }while (temperaturas[i]< -20 || temperaturas[i]>50);
                    }
                    System.out.println("Temperaturas registradas...");
                    break;
                }
                case 2->{
                    if (temperaturas!=null){
                        System.out.println("=====MOSTRAR TEMPERATURAS=====");
                        mostrarTemperaturas(temperaturas);
                    }else {
                        System.out.println("Error, llena el numero 1 primero...");
                    }
                    break;
                }
                case 3->{
                    if (temperaturas!=null){
                        System.out.println("=====VER ESTADISTICAS=====");
                        System.out.println("Promedio: "+promedioTemperaturas(temperaturas));
                        System.out.println("Temperatura maxima: "+temperaturaMaxima(temperaturas));
                        System.out.println("Temperatura minima: "+temperaturaMinima(temperaturas));
                    }else {
                        System.out.println("Error, llena el numero 1 primero...");
                    }
                    break;
                }
                case 4->{
                    if (temperaturas!=null){
                        System.out.println("=====BUSCAR TEMPERATURAS=====");
                        System.out.println("Ingresa la temperatura a buscar:");
                        temperaturaBuscar=Double.parseDouble(entrada.nextLine());
                        var dia=buscaTemperatura(temperaturas,temperaturaBuscar);
                        if (dia!=-1){
                            System.out.println("Temperatura encontrada en el dia "+(dia+1));
                        }else {
                            System.out.println("Temperatura no encontrada");
                        }
                    }
                    else {
                        System.out.println("Error, llena el numero 1 primero...");
                    }
                    break;
                }
                case 5->{
                    if (temperaturas!=null){
                        System.out.println("=====APLICAR FACTOR DE CORRECCION=====");
                        System.out.println("Ingresa el factor de correccion:");
                        factor=Double.parseDouble(entrada.nextLine());
                        if (factor>0){
                            factorDeCorreccion(temperaturas, factor);
                            System.out.println("Temperaturas corregidas");
                            //reutilizar la funcion que muestra las temperaturas
                            mostrarTemperaturas(temperaturas);
                        }else {
                            System.out.println("Error...");
                        }
                    }else {
                        System.out.println("Error, llena el numero 1 primero...");
                    }
                    break;
                }
                case 6->{
                    if (temperaturas!=null){
                        System.out.println("=====ORDENAR TEMPERATURAS=====");
                        System.out.println("=====ORDENAR TEMPERATURAS (MENOR A MAYOR)=====");
                        ordenarMenorAMayor(temperaturas); // Ordena los datos reales compartidos en la RAM
                        System.out.println("Temperaturas organizadas con éxito:");
                        mostrarTemperaturas(temperaturas); // Muestra la lista final ordenada
                    }else {
                        System.out.println("Error, llena el numero 1 primero...");
                    }
                    break;
                }
                case 7->{
                    System.out.println("=====SALIR=====");
                    break;
                }
                default -> {
                    System.out.println("Valor fuera de rango");
                }
            }
        }
    }
}
