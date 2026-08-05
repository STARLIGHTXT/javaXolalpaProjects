package bateria;

public class Bateria {
    //atributos
    private int carga;
    private boolean enchufado;
    //constructor
    public Bateria(int cargaInicial){
        if (cargaInicial>=0 && cargaInicial<=100 ){
            this.carga=cargaInicial;
        }else {
            this.carga=0;
        }
        this.enchufado=false;
    }
    //GETTERS y SETTERS
    public int getCarga() {
        return this.carga;
    }
    public void setCarga(int carga) {
        if (carga>=0 && carga<=100){
            this.carga = carga;
        }
        else {
            System.out.println("Error");
        }
    }
    public boolean isEnchufado() {
        return this.enchufado;
    }
    public void setEnchufado(boolean enchufado) {
        this.enchufado = enchufado;
    }
    //METODOS
    //metodo enchufar , su funciones cambiar el estado de enchufado a true y si ya lo estaba no hace nada
    public void enchufar(){
        if (!this.enchufado){
             this.enchufado=true;
        }
    }
    //metodo desenchufar , cambia el estado de enchufado a false
    public void desenchufar(){
        if (this.enchufado){
             this.enchufado=false;
        }
    }
    //metodo cargar, solo si esta enchufado y carga es menor que 100, aumentar la carga en 1  sin superar 100
    public void cargar(){
         if (this.enchufado && (this.carga<100 && this.carga>=0)){
             this.carga++;
         }
    }
    //usar  recibe minutos y reduce la carga en 1 por cada minuto sin que la carga baje a cero
    public void usar(int minutos){
        if (this.carga>0 && this.carga<=100){
            for (int i=minutos;i>0;i--){
                this.carga--;
                if (this.carga<0){
                    this.carga=0;
                }
            }
        }
    }
    public void mostrar(){
        System.out.println("Carga: "+this.carga);
        System.out.println("Enchufado? :"+((this.enchufado)? "Está enchufado":"No está enchufado"));
    }
}
