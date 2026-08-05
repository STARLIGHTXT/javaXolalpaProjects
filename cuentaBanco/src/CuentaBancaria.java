public class CuentaBancaria {
    //atributos
    private String numeroCuenta;
    private double saldo;
    private String titular;
    //Constructor
    public CuentaBancaria(String numeroCuenta,String titular){
        setNumeroCuenta(numeroCuenta);
        setTitular(titular);
        setSaldo(0.0);
    }
    //GETTERS Y SETTERS
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (!numeroCuenta.isEmpty()){
            this.numeroCuenta = numeroCuenta;
        }else {
            this.numeroCuenta="0000000";
            System.out.println("Error al introducir el numero de cuenta...");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo>=0.0){
            this.saldo = saldo;
        }else {
            this.saldo=0.0;
            System.out.println("Error al introducir el saldo");
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular!=null && !titular.isEmpty()){
            this.titular = titular;
        }else {
            this.titular="Nombre titular";
            System.out.println("Error al ingresar el titular");
        }
    }
    //metodos
    public void depositar(double monto){
        if (monto>0.0){
            this.saldo+=monto;
        }else {
            System.out.println("Error al de´positar");
        }
    }
    public boolean retirar(double monto){
        if (this.saldo>=monto){
            this.saldo-=monto;
            return true;
        }
        System.out.println("Error al intentar retirar...");
        return false;
    }
    public void mostrarInfo(){
        System.out.printf("Numero de cuenta: %s | Titular: %s | Saldo:%.2f%n",getNumeroCuenta(),getTitular(),getSaldo());
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1=new CuentaBancaria("REBE453","Carlos Xolalpa");
        //depositar 100
        cuenta1.depositar(100);
        cuenta1.mostrarInfo();
        //Retirar 30 euros
        cuenta1.retirar(30);
        cuenta1.mostrarInfo();
        //Intentar retirar 200 euros
        cuenta1.retirar(200);
        cuenta1.mostrarInfo();
    }
}
