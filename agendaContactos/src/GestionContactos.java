import java.util.ArrayList;

public class GestionContactos implements ContactoService{
    private final ArrayList<Contacto>contactos;
    //CONSTRUCTOR
    public GestionContactos(){
        contactos=new ArrayList<>();
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public boolean agregarContacto(Contacto c) {
        for (Contacto cont:contactos){
            if (cont.getNombre().equalsIgnoreCase(c.getNombre()) ){
                return false;
            }
        }
        if (c==null || !c.validar()){
            return false;
        }else {
            contactos.add(c);
            return true;
        }
    }

    @Override
    public void mostrarTodos() {
        if (contactos.isEmpty()){
            System.out.println("Aun no hay contactos agragados");
            return;
        }
        for (Contacto contact: contactos){
            if (contact instanceof ContactoEmpresarial contactoEmp){
                System.out.println(contactoEmp);
            }else {
                System.out.println(contact.toString());
            }
        }
    }
    @Override
    public Contacto buscarPorNombre(String nombre) {
        if (nombre==null || nombre.isEmpty()){
            return null;
        }
        for (Contacto cont: contactos){
            if (cont.getNombre().equalsIgnoreCase(nombre)){
                return cont;
            }
        }
        return null;
    }
}
