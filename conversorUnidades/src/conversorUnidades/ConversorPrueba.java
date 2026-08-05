package conversorUnidades;

public class ConversorPrueba {

    public static void main(String[] args) {
        System.out.println("=====Kilometros a millas=====");
        double resultado=ConversorUnidades.kmAMillas(27);
        System.out.println(resultado);
        resultado=ConversorUnidades.kmAMillas(18);
        System.out.println(resultado);
        System.out.println("=====Millas a Kilometros=====");
        resultado=ConversorUnidades.millasAKm(16.777017);
        System.out.println(resultado);
        resultado=ConversorUnidades.millasAKm(11.184678);
        System.out.println(resultado);
        System.out.println("=====Celcious a Farenheit=====");
        resultado=ConversorUnidades.celciusAFarenheit(10);
        System.out.println(resultado);
        resultado=ConversorUnidades.celciusAFarenheit(17);
        System.out.println(resultado);
        System.out.println("=====Farenheit a Celcius=====");
        resultado=ConversorUnidades.farenheitACelcius(12);
        System.out.println(resultado);
        resultado=ConversorUnidades.farenheitACelcius(25);
        System.out.println(resultado);
        System.out.println("=====LITROS A GALONES=====");
        resultado=ConversorUnidades.litrosAGalones(12);
        System.out.println(resultado);
        resultado=ConversorUnidades.litrosAGalones(25);
        System.out.println(resultado);
        System.out.println("=====GALONES A LITROS=====");
        resultado=ConversorUnidades.galonesALitros(14);
        System.out.println(resultado);
        resultado=ConversorUnidades.galonesALitros(46);
        System.out.println(resultado);
    }
}
