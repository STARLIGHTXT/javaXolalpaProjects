import javax.swing.plaf.PanelUI;

public abstract class Persona {
    private String nombre;
    public Persona(String nombre){
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String pnombre) {

        this.nombre = nombre;
    }
    public abstract void tipo();
}
