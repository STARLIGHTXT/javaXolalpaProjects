public class Empleado {
    private  String nombre;
    private int id;
    //CONSTRUCTOR
    public Empleado(String nombre,int id){
        setNombre(nombre);
        setId(id);
    }
    //GETTERS Y SETTERS
    public int getId() {
        return id;
    }
    public void setId(int id) {
        if (id>0){
            this.id = id;
        }else {
            this.id=0;
            System.out.println("Error de Id");
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Nombre error";
            System.out.println("Error en el nombre");
        }
    }
    //METODOS
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+"| ID: "+getId());
    }
    public double calcularSueldo(){//Aplicando polimorfismo, funcuiona como llave para sobreescribir en las clases hijas
        return 0.0;
    }
}
