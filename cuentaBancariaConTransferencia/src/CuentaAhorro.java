public class CuentaAhorro extends Cuenta implements Transferible{
    private double saldoMinimo;
    //constructor
    public CuentaAhorro(String numeroCuenta,double saldo,String titular,double saldoMinimo){
        super(numeroCuenta, saldo, titular);
        setSaldoMinimo(saldoMinimo);
    }

    public double getSaldoMinimo() {
        return saldoMinimo;
    }

    public void setSaldoMinimo(double saldoMinimo) {
        if (saldoMinimo>=1000){//saldo minimo=1000
            this.saldoMinimo = saldoMinimo;
        }else {
            throw new IllegalArgumentException("Error al ingresar el saldo minimo...");
        }
    }
    //METODOS E IMPLEMENTACIONES

    @Override
    public boolean retirar(double monto) {
        if (getSaldo()-monto>=this.saldoMinimo){
            setSaldo(getSaldo()-monto);
            return true;
        }else {
            throw new IllegalArgumentException("Error al hacer el retiro...");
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
