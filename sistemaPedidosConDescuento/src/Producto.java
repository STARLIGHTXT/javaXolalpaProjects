public abstract class Producto {
    private String id;
    private String nombre;
    private double precio;
    private int stock;
    //constructor
    public Producto(String id,String nombre,double precio,int stock){
        setId(id);
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
    //getters y setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id.isEmpty()){
            throw new IllegalArgumentException("Id vacio");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0){
            throw new IllegalArgumentException("Precio no valido");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock<=0){
            throw new IllegalArgumentException("Stock no valido o insuficiente");
        }
        this.stock = stock;
    }
    //metodos
    public abstract double aplicarDescuento(double porcentaje);
    public String toString(){
        return "Id:"+getId()+" | Nombre:"+getNombre()+" | Precio:"+getPrecio()+" | Stock:"+getStock();
    }
}
