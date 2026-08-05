import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Clientes>listaClientes=obtenerClientes();
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el numero de cliente a enviar un paquete:");
        int nroCliente=Integer.parseInt(entrada.nextLine());
        Optional<Clientes> nuevoCliente= buscarCliente(listaClientes,nroCliente);
        //verificar cliente
        if (nuevoCliente.isPresent()){
            Optional<String> direccion= obtenerDireccion(nuevoCliente);
            //verificar si obtuvo direccion o no
            if (direccion.isPresent()){
                System.out.println("La direccion del cliente es:"+direccion.get());
            }else {
                System.out.println("Este cliente no tiene direccion");
            }
        }else {
            System.out.println("El cliente en cuestion no existe");
        }
    }
    private static Optional<String>obtenerDireccion(Optional<Clientes> cliente){
        return cliente
                .map(Clientes::getDireccion);
    }

    private static Optional<Clientes> buscarCliente(List<Clientes>listaClientes, int nroCliente) {
        return  listaClientes.stream()
                .filter(n->n.getNroCliente()==nroCliente)
                .findFirst();
    }
    private static List<Clientes> obtenerClientes(){
        List<Clientes>clientes= Arrays.asList(
                new Clientes(1, "Carlos", "Gómez", "Av. Principal 123", 5551234567L),
                new Clientes(2, "María", "López", "Calle Los Olivos 456", 5552345678L),
                new Clientes(3, "Juan", "Martínez", "Av. Reforma 789", 5553456789L),
                new Clientes(4, "Ana", "Rodríguez", null, 5554567890L),
                new Clientes(5, "Luis", "Fernández", "Av. Insurgentes 34", 5555678901L),
                new Clientes(6, "Sofía", "Pérez", "Calle Primavera 56", 5556789012L),
                new Clientes(7, "Diego", "Sánchez", null, 5557890123L),
                new Clientes(8, "Laura", "Torres", "Calle de la Paz 90", 5558901234L),
                new Clientes(9, "Javier", "Ramírez", "Av. Universidad 11", 5559012345L),
                new Clientes(10, "Elena", "Morales", "Calle Hidalgo 22", 5550123456L)
        );
        return clientes;
    }
}