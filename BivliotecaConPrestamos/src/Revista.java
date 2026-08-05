public class Revista extends Material{
    private int numeroEdicion;
    //Constructor
    public Revista(String titulo,int anio,int numeroEdicion){
        super(titulo, anio);
        setNumeroEdicion(numeroEdicion);
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        if (numeroEdicion>0){
            this.numeroEdicion = numeroEdicion;
        }else {
            throw new IllegalArgumentException("Error al ingresar el numero de edicion");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public String getTipo() {
        return "Revista";
    }
}
