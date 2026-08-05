public abstract class Cuenta {
    private String numeroCuenta;
    private double saldo;
    private String titular;
    //constructor
    public Cuenta(String numeroCuenta,double saldo,String titular){
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
        setTitular(titular);
    }
    //GETTERS Y SETTERS

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (!numeroCuenta.isEmpty()){
            this.numeroCuenta = numeroCuenta;
        }else {
            throw new IllegalArgumentException("Error al introducir numero de cuenta...");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo>=-500){
            this.saldo = saldo;
        }else {
            throw new IllegalArgumentException("Error al introducir saldo...");
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (!titular.isEmpty()){
            this.titular = titular;
        }else {
            throw new IllegalArgumentException("Error al ingresar el titular...");
        }
    }
    //METODOS E IMPLEMENTACIONES
    public void depositar(double monto){
        if (monto>=0){
            setSaldo(getSaldo()+monto);
        }else {
            System.out.println("No ha sido posible abonar su deposito...");
            throw new IllegalArgumentException("Error al depositar...");
        }
    }

    public abstract boolean retirar(double monto);
}
