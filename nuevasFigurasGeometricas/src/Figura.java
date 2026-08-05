public abstract class Figura {
    private String nombre;

    //constructor
    public Figura(String nombre) {
        setNombre(nombre);
    }

    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no ha sido ingresado");
        } else {
            this.nombre = nombre;
        }
    }

    //METODOS
    public abstract double calculoArea();

    public void mostrarInfo() {
        System.out.println("Nombre: " + getNombre());
    }
}