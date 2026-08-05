import java.util.ArrayList;

public class GestionVehiculos {
    public static boolean agregarVehiculo(ArrayList<Vehiculo> lista, Vehiculo v) {
        if (v == null) {
            throw new NullPointerException("Debes agregar un vehiculo...");
        } else {
            lista.add(v);
            return true;
        }
    }

    public static void mostrarTodos(ArrayList<Vehiculo> lista) {
        for (Vehiculo car : lista) {
            System.out.println("Vehiculo: " + car.getModelo() + " | Costo mantenimiento: " + car.calcularCostoMantenimiento());
        }
    }

    //aca hay que aplicar el concepto de downcasting para bajar de jerarquia  a la lista sde tipo Vehiculo
    public static void realizarMantenimientoATodos(ArrayList<Vehiculo> lista) {
        for (Vehiculo car : lista) {
            if (car instanceof Coche) {
                Coche miCoche = (Coche) car;//Acá realizo el downcasting aunque no me lo enseñó deepsek
                miCoche.realizarMantenimiento();
            } else if (car instanceof Moto miMoto) {
                miMoto.realizarMantenimiento();//simplificada , en el caso anterior puede ser así , pero lo dejo de forma
            }//explicita
        }
    }
}