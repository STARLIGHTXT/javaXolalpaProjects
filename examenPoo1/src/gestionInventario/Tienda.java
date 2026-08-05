package gestionInventario;

public class Tienda {
    //se hace uin arreglo de la clase producto , esto hace que al llenar este arreglo
    //reciba en cada slot del arreglo los parametros del constructor nombre,precio y stock
    private Producto[] productos;
    //el contador ayuda a validar que el arreglo no se desborde, si el contador llega a 10
    //indicar que ya no hay espacio en el arreglo
    private int contador;
    //constructor
    //se esta usando un construcctor vacio  porque no se va a ocupar
    //un objeto que use parametros de esta clase , por lo que solo ocupo el
    //constructor para inicializar los atributos
    public Tienda() {
        this.productos = new Producto[10];
        this.contador = 0;
    }


    //GETTERS Y SETTERS

    //creo que no son necesarios los getters y setters  porque realmente no los
    //estoy usando en ninguna parte
    public Producto[] getProductos() {
        return productos;
    }

    public void setProductos(Producto[] productos) {
        this.productos = productos;
    }

    public int getContador() {
        return contador;
    }
    public void setContador(int contador) {
        this.contador = contador;
    }
    //METODOS
    //aca se crea una variable de tipo Producto llamada p , el valor de p
    //es llenado con los valores ingresados por el usuario , se creó un objeto dentro del main
    // de tipo Producto y llamado nombre;  esta variable  es una instancia de la clase
    //Producto la cual tiene un constructor  que inicializa y verifics que los valores de nombre , precio y stock sean correctos
    //estos valores son pasados a la variable p que se recibe como parametro en este metodo, luegop se hace una
    //comparacion , si el valor de contador es menor al tamaño del arreglo productos entonces indica que hay espacio en el arreglo
    //el contador solo aumenta cada que el metodo es llamado y cumple la condicion , por lo que si o si
    //aumentará al agregar algun producto , por eso no puse  valores desde el inicio , aunque realmente no importaria porque
    //el contador si aumentaría al poner valores iniciales desde un objeto, luego dentro de que la condicion se cumpla
    //los valores asignados al objeto que se encuentran copiados en p pasan a this.productos en la posicion que indica el contador
    //si la condicion no se cumple regresa un mensaje de error y un false
    public boolean agregarProducto(Producto p) {
        if (this.contador < this.productos.length) {
            this.productos[this.contador] = p;
            this.contador++;
            return true;
        }
        System.out.println("Error...");
        return false;
    }
    //Este metodo aparece en el main por primera vez en el case 3  del main, se llama al metodo por medio
    //del objeto miTienda declarado en el main el cual es un objeto sin parametros debido al constructor , es decir , no hay que pasarle parametros
    //al llamarlo como en el caso del onjeto nombre  que se encuentra en el case 1
    //Se pide al usuario que ingrese el nombre del producto y se almacena en una variable , luego se llama a este metodo  y se le pasa  el nombre introducido por el usuario .
    //El funcionamiento es el siguiente : se hace un recorrido del arreglodesde 0 hasta el contador -1 en incremento, luego  se hace una comparacion
    // si this.productos , que es el arreglo en la posicion de i, el cual deberia de contener un nombre ingresado por el usuario , se compara
    // con  el nombre que el usuario esta buscando  y esta comparacion es verdadera, entonces
    //retorna el copntenido de this.productos en esa posicion  de lo contrario botar un error
    public Producto buscarProducto(String nombre) {
        for (int i = 0; i < this.contador; i++) {
            if (this.productos[i].getNombre().equals(nombre)) {
                return this.productos[i];
            }
        }
       System.out.println("El producto no existe en la tienda ...");
        return null;
    }
    //Recorre el arreglo hasta donde ha llegado el contador para evitar tener una excepcion
    public void mostrarTodos(){
          for (int i=0;i<this.contador;i++){
             this.productos[i].mostrarInfo();
          }
    }
    public void mostrarStockBajo(){
       for (int i=0;i<this.contador;i++){
          if (this.productos[i].getStock()<5){
             this.productos[i].mostrarInfo();
          }
       }
    }
    //porque aquí el metodo vender si necesita a la variable p para
    //acceder a el y no así con mostrarInfo en el metodo pasado?
    public  boolean venderProducto(String nombre,int cantidad){
      Producto p= buscarProducto(nombre);
      if (p != null){
         return p.vender(cantidad);
      }
      return false;
    }
    //este metodo aparece en el case 4 , llama al objeto quen hace instancia a esta clase  y llama a este metodo pasandole el
    //nombre del producto y la cantidad de stock, esto lo introduce el usuario por teclado
    //luego se declara una variable de tipo Producto , en donde se introduce el nombre  ingresado por el usuario en el main
    // y se alamacena en la variable de tipo Producto
    public boolean reponerProducto(String nombre,int cantidad){
       Producto p=buscarProducto(nombre);
       if (p!= null){
          p.reponer(cantidad);
          return true;
       }
       return false;
    }
}
