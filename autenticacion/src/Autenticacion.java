import java.util.Scanner;

public class Autenticacion {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        var usuario="elmamawebo";
        var contrasenia="perrita123+++";
        System.out.println("Ingresa tu usuario:");
        var usuarioIngresado=entrada.nextLine();
        System.out.println("Ingresa tu contraseña:");
        var contraseniaIngresada=entrada.nextLine();
        if (usuario.equals(usuarioIngresado) && contrasenia.equals(contraseniaIngresada)){
            System.out.println("Tus credenciales son correctas , puedes pasar");
        }else if(usuario.equals(usuarioIngresado) && !contrasenia.equals(contraseniaIngresada)){
            System.out.println("contraseña incorrecta , intentalo otra vez");
        }else if(!usuario.equals(usuarioIngresado) && contrasenia.equals(contraseniaIngresada)){
            System.out.println("usuario incorrecto , intentalo otra vez");
        }else {
            System.out.println("Credenciales incorrectas intentalo otra vez");
        }
    }
}
