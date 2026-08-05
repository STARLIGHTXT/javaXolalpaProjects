package conversorUnidades;

public class ConversorUnidades {
    static double kmAMillas(double kilometros){
        return kilometros*0.621371;
    }
    static double millasAKm(double millas){
        return  millas*1.60934;
    }
    static double celciusAFarenheit(double celcius){
        return celcius*((double) 9 /5)+32;
    }
    static  double farenheitACelcius(double fahrenheit){
        return (fahrenheit-32)*((double) 5 /9);
    }
    static double litrosAGalones(double litros){
        return litros/3.78541;
    }
    static double galonesALitros(double galones){
        return galones*3.78541;
    }
}
