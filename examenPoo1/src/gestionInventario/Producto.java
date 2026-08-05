package gestionInventario;

public class Producto {
    //Metodos privados
    private String nombre;
    private double precio;
    private  int stock;
    //constructor
    //El constructo inicializa los valores de nombre, precio y stock, tambien valida  dichos campos
    //directamente trayendo las validaciones de los setters
    public Producto(String nombre,double precio, int stock){
       setNombre(nombre);
       setPrecio(precio);
       setStock(stock);
    }
    //getters y setters
    public String getNombre() {
        return this.nombre;
    }
    //El setter de nombre realiza la validacion de que si el campo esta vacio entonces
    //regresar un nombre generico de lo contario retornar el nombre asignado por el usuario
    public void setNombre(String nombre) {
        if (!nombre.isEmpty()){
            this.nombre = nombre;
        }else {
            this.nombre="Producto";
            System.out.println("Error en el ingreso del nombre...");
        }
    }
    public double getPrecio() {
        return this.precio;
    }
    //se valida el capo de precio , la validacion pide que el precio sea mayor de 0.0, de lo
    //contrario regresa un valor geenrico de 0.0 y un mensaje de error
    public void setPrecio(double precio) {
        if (precio>0.0){
            this.precio = precio;
        }else {
            this.precio=0.0;
            System.out.println("Error, precio fuera dde rango...");
        }
    }
    public int getStock() {
        return this.stock;
    }
    //validacion del setter para el stock , valida que el stock sea mayor o igual a cero
    //de lo contrario regresa el valor de cero y un mensaje de error
    public void setStock(int stock) {
        if (stock>=0){
            this.stock = stock;
        }else {
            this.stock=0;
            System.out.println("Error, Valor del stock fuera de rango...");
        }
    }
    //METODOS

    //El primer metodo solo mues toma los getters para mostrar los datos generales de la tienda
    //como es public entonces podemos acceder al metodo dentro de otra clase y
    //ademas podemos reutilizarla dentro de otros metodos que pertenecen a otra clase
    public void mostrarInfo(){
        System.out.println("Nombre: "+getNombre()+" Precio: "+getPrecio()+" Stock: "+getStock());
    }
    //Este es el segundo metodo de tipo booleano , eso quiere decir que regresará forsozamente
    //un true o un false , se le ingresa un valor, el cual es venderStock, ese se ocupara para que el usuario
    //ingrese un valor entero en el main , el valor se copie a ese parametro , luego se analice
    //si la variable es mayor a cero y menor o igual a stock  ya que  no se puede comprar mas producto del que hay
    // a la hora de restar el stock  quedaría una cantiodad negativa de stock(realmente venderStock  obtiene su valor de un mrtodo perteneciente a la clase Tienda)
    public boolean vender(int venderStock){
        if (venderStock>0 && venderStock<=this.stock){
            this.stock-=venderStock;
            return true;
        }
        System.out.println("No hay suficiente stock");
        return false;
    }
    //El metodo reponer recibe una variable desde la clase Tienda,especificamente desde reponerProducto
    //si es mayor o igual a cero entonces toma el valor del stock y se lo suma a si mismo  mas la variable ingresada, si existe un error regresa
    //un mensaje de error y el valor de -1
    public int reponer(int sumaStock){
        if (sumaStock>=0){
            this.stock+=sumaStock;
            return this.stock;
        }
        System.out.println("Error...");
        return -1;
    }
}
//Esta clase basicamente usa metopdos reutilizabeles en la clase Tienda , en su mayoría
//los  parametros utilizados aquí son valores obtenidos porla clase anterior desde el main

//dudas que surgieron:
//sigo sin entender bien el porque la clase Tienda tiene el constructor vacío , mientras que la de producto no
//, creo que no tiene mucho sentido  si no estoy inicializando valores en el main(ya vi que si ocupé
// el constructor inicializado para meter valores en la opcion 1 del main)
//duda resuelta : el constructor con parametros lo estoy usuando para pedir valores al uduario directamente

//en el metodo reponerProducto porque  se inicializa una variable de tipo Producto y no un string ? al igual que en el metodo de venderProducto , los metodos no son accesibles solo mandando a llamar la variable
//declarada con tipo Producto.metodo
