package persona;

public class pruebaPersona {
    public static void main(String[] args) {
        Persona persona1=new Persona("Carlos","Xolalpa");
        Persona persona2=new Persona("Daniela","Torres");

        //System.out.println(persona1.muestraNombre()); Esrto no se puede porque los atributos son privados
        //por lo que debe de hacerse de la siguiente forma:
        System.out.println("Nombre: "+persona1.getNombre()+" Apellido: "+persona1.getApellido());
        //Para cambiar el valor del atrubuto deseado
        persona1.setApellido("Torres");
        persona1.setNombre("Juan");
        persona1.muestraNombre();

        persona2.muestraNombre();
        persona2.setApellido("Calbillo");
        persona2.setNombre("Gamaliel");
        persona2.muestraNombre();
    }
}
