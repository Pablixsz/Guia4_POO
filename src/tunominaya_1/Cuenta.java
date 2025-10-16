package tunominaya_1;

public abstract class Cuenta {
    private String numeroCuenta;
    protected double saldo;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public String obtenerNumeroCuenta() { return numeroCuenta; }
    public double obtenerSaldo() { return saldo; }

    public abstract void depositar(double cantidad);
    public abstract boolean retirar(double cantidad);

    @Override
    public String toString() {
        return String.format("Cuenta N°: %s - Saldo: $%.2f", numeroCuenta, saldo);
    }
}
