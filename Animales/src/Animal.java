public abstract class Animal {
    private String nombre;
    private int edad;
    //CONSTRUCTOR
    public Animal(String nombre,int edad){
        setNombre(nombre);
        setEdad(edad);
    }
    //GETTERS Y SETTERS

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad>=0){
            this.edad = edad;
        }else {
            throw new IllegalArgumentException("Error al ingresar edad");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            throw new IllegalArgumentException("Error al ingresar nombre...");
        }
    }
    //METODOS E IMPLEMENTACIONES
   // public abstract void hacerSonido();
}
