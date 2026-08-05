import java.util.ArrayList;

public class GestionCuentas {
    public static boolean agregarCuenta(ArrayList<Cuenta>lista,Cuenta c){
        for (Cuenta bill:lista){
            if (bill.getNumeroCuenta().equalsIgnoreCase(c.getNumeroCuenta())){
                throw new IllegalArgumentException("La cuenta ingresada ya existe...");
            }
        }
        lista.add(c);
        return true;
    }
    public static void mostrarTodos(ArrayList<Cuenta>lista){
        if (lista.isEmpty()){
            throw new IllegalArgumentException("La lista esat vacía...");
        }else {
            for (Cuenta bill:lista){
                System.out.println("Titular: "+bill.getTitular()+" | Numero de cuenta: "+bill.getNumeroCuenta());
            }
        }
    }
    public static Cuenta buscarCuentaPorNumero(ArrayList<Cuenta>lista,String numeroCuenta){
        for (Cuenta bill:lista){
            if (bill.getNumeroCuenta().equalsIgnoreCase(numeroCuenta)){
                return bill;
            }
        }
        return null;
    }
}
