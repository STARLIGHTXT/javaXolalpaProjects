import java.util.ArrayList;
import java.util.List;

public class Menu {
    public static void main(String[] args) {

        ValidadorEmail nuevoValidador=new ValidadorEmail();
        List<String>emails=new ArrayList<>();
        List<Integer>numeros=new ArrayList<>();
        emails.add("car@gmail.com");
        emails.add("sahu@gmail.com");
        emails.add("khoprijtug.com");
        emails.add("jgkijg@gmail.com");
        emails.add("efifohei.com");
        ClaseUtilitaria.filtrarValidos(emails,nuevoValidador);
    }
}
