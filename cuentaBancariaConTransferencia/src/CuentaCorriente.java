public class CuentaCorriente extends Cuenta implements Transferible{
    private double sobregiroMaximo;
    //constructor
    public CuentaCorriente(String numeroCuenta,double saldo,String titular,double sobregiroMaximo){
        super(numeroCuenta,saldo,titular);
        setSobregiroMaximo(sobregiroMaximo);
    }
    //getters y setter

    public double getSobregiroMaximo() {
        return sobregiroMaximo;
    }

    public void setSobregiroMaximo(double sobregiroMaximo) {
        if (sobregiroMaximo<=500 && sobregiroMaximo>0){
            this.sobregiroMaximo = sobregiroMaximo;
        }else {
            throw new IllegalArgumentException("Error al ingresar sobregiro...");
        }
    }
    //metodos e implementaciones

    @Override
    public boolean retirar(double monto) {
        if (getSaldo()-monto>= -this.sobregiroMaximo){
            setSaldo(getSaldo()-monto);
            return true;
        }else {
            throw new IllegalArgumentException("Error al retirar...");
        }
    }

    @Override
    public boolean transferir(Cuenta destino, double monto) {
        if (retirar(monto)){
            destino.depositar(monto);
            return true;
        }
        return false;
    }
}
