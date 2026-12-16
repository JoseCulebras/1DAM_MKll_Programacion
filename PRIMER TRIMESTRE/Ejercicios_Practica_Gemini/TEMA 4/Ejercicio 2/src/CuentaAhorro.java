public class CuentaAhorro {
    private String titular;
    private double saldo;


    public CuentaAhorro(String titular, double saldoInicial) {
        this.titular = titular;

        if (saldoInicial < 0){
            this.saldo = 0;

        }else{
            this.saldo = saldoInicial;
        }
    }

    public CuentaAhorro(String titular) {
        this(titular, 0);
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad){
        if (cantidad > 0){
            this.saldo += cantidad;
        }
    }

    public void retirar(double cantidad){
        if (cantidad > 0 && cantidad <= saldo){
            this.saldo -= cantidad;

        }else{
            System.out.println("\nNo se puede realizar la operación.");
        }
    }
}
