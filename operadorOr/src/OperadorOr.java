public class OperadorOr {
    public static void main(String[] args) {
        //sentencia if y operador logico or
        //Sergio quiere asistir al juego de su hijo
        //solo puede asistir si tiene vacaciones o es dia de descanso
        var dia="martes";
        var descanso=false;
        var vacaciones=false;
        if (descanso==true || vacaciones==true){
            System.out.println("Sergio puede asistir al juego de Mateo");
        }else{
            System.out.println("Sergio está ocupado");
        }


    }
}
