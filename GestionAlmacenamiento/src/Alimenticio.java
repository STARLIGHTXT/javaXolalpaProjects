public class Alimenticio extends Productos {
    private String fechaCaducidad;
    //constructor
    public Alimenticio(String codigo,String nombre,double precio,String fechaCaducidad){
        super(codigo,nombre,precio);
        setFechaCaducidad(fechaCaducidad);
    }
    //getters and setters

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        if (fechaCaducidad.isEmpty()){
            throw new IllegalArgumentException("Fecha de caducidad vacía");
        }else {
            this.fechaCaducidad = fechaCaducidad;
        }
    }
    //metodos e implementaciones

    @Override
    public String getTipo() {
        return "Producto Alimenticio";
    }

    @Override
    public String toString() {
        return super.toString()+" | Fecha de caducidad:"+getFechaCaducidad();
    }
}
